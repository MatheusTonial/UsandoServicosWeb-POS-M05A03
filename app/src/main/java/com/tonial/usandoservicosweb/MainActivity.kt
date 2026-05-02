package com.tonial.usandoservicosweb

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.tonial.usandoservicosweb.api.RetrofitClient
import com.tonial.usandoservicosweb.model.EnderecoViaCep
import org.ksoap2.SoapEnvelope
import org.ksoap2.serialization.SoapObject
import org.ksoap2.serialization.SoapSerializationEnvelope
import org.ksoap2.transport.HttpTransportSE
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var etNumero: EditText
    private lateinit var tvResultado: TextView
    private lateinit var btConverter: Button

    private val NAMESPACE = "http://www.dataaccess.com/webservicesserver/"
    private val URL = "https://www.dataaccess.com/webservicesserver/NumberConversion.wso"
    private val METHOD_NAME = "NumberToWords"
    private val SOAP_ACTION = "${NAMESPACE}${METHOD_NAME}"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etNumero = findViewById(R.id.etNumero)
        tvResultado = findViewById(R.id.tvResultado)
        btConverter = findViewById(R.id.btConverter)
    }

    fun btConverterOnClick(view: View) {

        Thread{

            try{
                val request = SoapObject(NAMESPACE, METHOD_NAME).apply {
                    addProperty("ubiNum", etNumero.text.toString())

                }

//                val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
//                    dotNet = true
//                    setOutputSoapObject(request)
//                }
//
//                val transport = HttpTransportSE(URL, 30000)
//                transport.debug = true
//
//                transport.call(SOAP_ACTION, envelope)
//
//                val retorno = envelope.response.toString()
                val resposta: Response<EnderecoViaCep?>? = RetrofitClient.viaCepService.buscarCep(etNumero.text.toString()).execute()

                runOnUiThread{
                    tvResultado.text = resposta?.body()?.logradouro.toString()
                }

            }catch (e: Exception){
                runOnUiThread{

                    tvResultado.text = "Erro: ${e.message}"

                }
            }


        }.start()

    }
}