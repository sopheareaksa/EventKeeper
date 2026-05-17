import java.io.BufferedReader
import java.io.InputStreamReader
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Timer

class EventKeeper {
    private val events = mutableListOf<Event>()
    private val reader = BufferedReader(InputStreamReader(System.`in`))
    private val timer = Timer()

    fun start() {
        var running = true
        while (running) {
            println("\n--- EventKeeper Menu ---")
            println("1. Add Event")
            println("2. View Event")
            println("3. Search Event")
            println("4. Update Event")
            println("5. Remove Event")
            println("6. Exit")
            print("Enter your choice: ")
            when (reader.readLine()) {
                "1" -> addEvent()
                "2" -> viewEvent()
                "3" -> searchEvent()
                "4" -> updateEvent()
                "5" -> removeEvent()
                "6" -> running = false
                else -> println("Invalid input. Please try again.")
            }
        }
    }

    private fun addEvent() {
        print("Enter Event Title: ")
        val title = reader.readLine() ?: ""
        print("Enter Event Description: ")
        val description = reader.readLine() ?: ""
        print("Enter Event Date (YYYY-MM-DD): ")
        val dateString = reader.readLine() ?: ""
        val date = LocalDate.parse(dateString, DateTimeFormatter.ISO_LOCAL_DATE)
        print("Enter Event Time (HH:MM): ")
        val timeString = reader.readLine() ?: ""
        val time = LocalTime.parse(timeString, DateTimeFormatter.ISO_LOCAL_TIME)
        val newEvent = Event(title, description, date, time)
        events.add(newEvent)
        println("Event '$title' added successfully!")
    }
    private fun viewEvent() {
        if (events.isEmpty()) {
            println("No events scheduled.")
        } else {
            println("\n--- Scheduled Events ---")
            events.forEachIndexed { index, event ->
                println("${index + 1}. ${event.title} on ${event.eventDate} at ${event.eventTime}")
            }
        }
    }
    private fun searchEvent() {
        print("Enter the title of the event to search: ")
        val searchTitle = reader.readLine() ?: ""
        val foundEvents = events.filter { it.title.contains(searchTitle, ignoreCase = true) }
        if (foundEvents.isEmpty()) {
            println("No events found with the title: '$searchTitle'")
        } else {
            println("\n--- Search Results ---")
            foundEvents.forEach { event ->
                println("${event.title} on ${event.eventDate} at ${event.eventTime}")
            }
        }
    }
    private fun updateEvent() {
        print("Enter the number of the event to update: ")
        val eventNumber = reader.readLine()?.toIntOrNull()
        if (eventNumber != null && eventNumber in 1..events.size) {
            val index = eventNumber - 1
            val currentEvent = events[index]
            println("Updating event: ${currentEvent.title}")
            print("Enter New Title (or press Enter to keep '${currentEvent.title}'): ")
            val newTitle = reader.readLine()
            val titleToUse = if (newTitle.isNullOrBlank()) currentEvent.title else newTitle
            print("Enter New Description (or press Enter to keep '${currentEvent.description}'): ")
            val newDescription = reader.readLine()
            val descriptionToUse = if (newDescription.isNullOrBlank()) currentEvent.description else newDescription
            events[index] = currentEvent.copy(title = titleToUse, description = descriptionToUse)
            println("Event updated successfully!")

        } else {
            println("Invalid event number.")
        }
    }
    private fun removeEvent() {
        if (events.isEmpty()) {
            println("No events to remove.")
            return
        }
        println("\n--- Current Events ---")
        events.forEachIndexed { index, event ->
            println("${index + 1}. ${event.title}")
        }
        print("Enter the number of the event to remove: ")
        val eventNumber = reader.readLine()?.toIntOrNull()
        if (eventNumber != null && eventNumber in 1..events.size) {
            val removedEvent = events.removeAt(eventNumber - 1)
            println("Event '${removedEvent.title}' removed successfully!")
        } else {
            println("Invalid event number.")
        }
    }
}
