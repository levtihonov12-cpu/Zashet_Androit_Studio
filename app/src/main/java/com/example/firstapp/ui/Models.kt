import java.io.Serializable

data class Topic(val id: Int, val title: String, val description: String) : Serializable
data class Question(val text: String, val options: List<String>, val correctIndex: Int) : Serializable

object QuizData {
    val topics = listOf(
        Topic(1, "Кино и мультфильмы", "Фильмы и анимация"),
        Topic(2, "География и приключения", "Страны и путешествия"),
        Topic(3, "Еда и кулинария", "Блюда и традиции")
    )

    fun getQuestions(topicId: Int): List<Question> = when (topicId) {
        1 -> listOf(
            Question("Режиссёр фильма «Начало»?", listOf("Спилберг", "Нолан", "Кэмерон", "Скотт"), 1),
            Question("Первый полнометражный мультфильм Pixar?", listOf("Немо", "Монстры", "Игрушки", "Рататуй"), 2),
            Question("Кто сыграл Тони Старка?", listOf("Эванс", "Дауни мл.", "Руффало", "Хемсворт"), 1),
            Question("Год выхода первого Гарри Поттера?", listOf("1999", "2001", "2003", "2005"), 1),
            Question("Планета в «Аватаре»?", listOf("Пандора", "Татуин", "Арракис", "Нави"), 0)
        )
        2 -> listOf(
            Question("Самая длинная река?", listOf("Амазонка", "Нил", "Янцзы", "Миссисипи"), 1),
            Question("Столица Австралии?", listOf("Сидней", "Мельбурн", "Канберра", "Брисбен"), 2),
            Question("Кто первым достиг Южного полюса?", listOf("Скотт", "Шеклтон", "Амундсен", "Пири"), 2),
            Question("Самый большой океан?", listOf("Атлантический", "Индийский", "Ледовитый", "Тихий"), 3),
            Question("Где находится Мачу-Пикчу?", listOf("Боливия", "Перу", "Чили", "Колумбия"), 1)
        )
        3 -> listOf(
            Question("Откуда суши?", listOf("Китай", "Корея", "Япония", "Вьетнам"), 2),
            Question("Основа гуакамоле?", listOf("Помидоры", "Авокадо", "Огурцы", "Баклажаны"), 1),
            Question("Самая дорогая специя?", listOf("Ваниль", "Корица", "Шафран", "Кардамон"), 2),
            Question("Из чего делают хумус?", listOf("Чечевица", "Фасоль", "Горох", "Нут"), 3),
            Question("Родина карбонары?", listOf("Франция", "Италия", "Испания", "Греция"), 1)
        )
        else -> emptyList()
    }
}