import java.time.LocalDate
import java.time.LocalTime
data class Event(
    val title: String,
    val description: String,
    val eventDate: LocalDate,
    val eventTime: LocalTime
)