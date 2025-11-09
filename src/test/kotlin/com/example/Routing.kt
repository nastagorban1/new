package com.example

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import com.example.model.* //

fun Application.configureRouting() {

    routing {

        get("/tasks") {
            val tasks = TaskRepository.allTasks()
            call.respondText(
                contentType = ContentType.Text.Html,
                text = tasks.tasksAsTable()
            )
        }

        get("/tasks/byPriority/{priority?}") {
            val priorityAsText = call.parameters["priority"]
            if (priorityAsText == null) {
                call.respond(HttpStatusCode.BadRequest, "Priority parameter is missing")
                return@get
            }

            try {
                val priority = Priority.valueOf(priorityAsText)
                val tasks = TaskRepository.tasksByPriority(priority)

                if (tasks.isEmpty()) {
                    call.respond(HttpStatusCode.NotFound, "No tasks found for priority: $priority")
                } else {
                    call.respondText(
                        contentType = ContentType.Text.Html,
                        text = tasks.tasksAsTable()
                    )
                }

            } catch (ex: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, "Invalid priority value")
            }
        }
    }
}
