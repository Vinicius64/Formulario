package br.edu.ifsp.scl.ads.prdm.sc3033406.formulario

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import br.edu.ifsp.scl.ads.prdm.sc3033406.formulario.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationBarView

class MainActivity : AppCompatActivity() {
    private val amb : ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(amb.root)

        amb.estadoCivilSp.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val estadoCivilView = (view as TextView).text.toString()
                //val estadoCivil = resources.getStringArray(R.array.estado_civil)[position]
                if(estadoCivilView.equals("Casado(a)")){
                    amb.conjugeLl.visibility = View.VISIBLE
                }else{
                    amb.conjugeLl.visibility = View.GONE
                    amb.nomeConjugeEt.setText("")
                    amb.sobrenomeConjugeEt.setText("")
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }
    }
}