package br.sp.etec.sebrae.applogin1.model

import java.util.Date

data class Boleto(
    val id : Long,
    val descriçao : String,
    val Nome : String,
    val valor : Double,
    val vencimento : String
)
