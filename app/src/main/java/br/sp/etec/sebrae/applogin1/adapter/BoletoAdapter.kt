package br.sp.etec.sebrae.applogin1.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintSet
import androidx.recyclerview.widget.RecyclerView
import br.sp.etec.sebrae.applogin1.R
import br.sp.etec.sebrae.applogin1.model.Boleto

class BoletoAdapter(val boletos: List<Boleto>)
    : RecyclerView.Adapter<BoletoAdapter.BoletoViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BoletoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_boleto, parent, false)
        return BoletoAdapter.BoletoViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: BoletoViewHolder,
        position: Int
    ) {
        val boleto = boletos[position]
        holder.taxa.text = boleto.descriçao
        holder.valor.text = boleto.valor.toString()
        holder.vencimento.text = boleto.vencimento
    }

    override fun getItemCount(): Int {
        return  boletos.size
    }

    class BoletoViewHolder(itemView : View): RecyclerView.ViewHolder(itemView){
        val taxa : TextView = itemView.findViewById(R.id.TxtTitulo)
        val valor : TextView = itemView.findViewById(R.id.TxtValor)
        val vencimento : TextView = itemView.findViewById(R.id.Txtdata)

    }

}