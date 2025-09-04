package vcnmb.rwanvig.jetpackbackpoki.navigation

object AppRoutes {
    const val HOME="home"
    const val DETAIL="detail/{pokemonName}"
    const val  ABOUT ="about"

    fun createDetailRoute(pokemonName:String) = "detail/$pokemonName"
}