import kotlin.random.Random

// Data Model for the Interactive Game Prototype Simulator
data class Game(
    val id: Int,
    val name: String,
    val description: String,
    val genre: String,
    val levels: List<Level>
)

data class Level(
    val id: Int,
    val name: String,
    val description: String,
    val obstacles: List<Obstacle>,
    val rewards: List<Reward>
)

data class Obstacle(
    val id: Int,
    val name: String,
    val description: String,
    val difficulty: Int,
    val rewardId: Int?
)

data class Reward(
    val id: Int,
    val name: String,
    val description: String,
    val points: Int
)

// Simulator Class
class Simulator {
    private var currentGame: Game? = null
    private var currentLevel: Level? = null
    private var score: Int = 0

    fun startGame(gameId: Int) {
        // Load game data from database or storage
        val games = listOf(
            Game(1, "Adventure", "Explore the world", "Adventure", listOf(
                Level(1, "Forest", "Dark and mysterious", listOf(
                    Obstacle(1, "Spider Web", "Sticky situation", 2, 1),
                    Obstacle(2, "Troll", "Big and ugly", 5, 2)
                ), listOf(
                    Reward(1, "Golden Coin", "Shiny and valuable", 10),
                    Reward(2, "Magic Sword", "Powerful and cool", 20)
                ))
            ))
        )
        currentGame = games.find { it.id == gameId }
        if (currentGame != null) {
            startLevel(1)
        }
    }

    fun startLevel(levelId: Int) {
        currentLevel = currentGame?.levels?.find { it.id == levelId }
        if (currentLevel != null) {
            println("You are now in ${currentLevel.name}.")
            simulateLevel()
        }
    }

    private fun simulateLevel() {
        val obstacle = currentLevel?.obstacles?.random()
        if (obstacle != null) {
            val difficulty = obstacle.difficulty
            val rolled = Random.nextInt(1, 11)
            if (rolled >= difficulty) {
                val rewardId = obstacle.rewardId
                val reward = currentLevel?.rewards?.find { it.id == rewardId }
                if (reward != null) {
                    score += reward.points
                    println("You overcame the obstacle and earned ${reward.points} points!")
                } else {
                    println("You overcame the obstacle, but there is no reward.")
                }
            } else {
                println("You failed to overcome the obstacle.")
            }
        }
    }

    fun getScore(): Int {
        return score
    }
}