package mx.itson.edu.practica3

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class ProductosActivity : AppCompatActivity() {
    var menu: ArrayList<Product> = ArrayList<Product>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_productos)

        var menuOption: String? = intent.getStringExtra("menuType")
        agregarProductos(menuOption)
        val imageHeader: ImageView = findViewById(R.id.imageView)

        when(menuOption){
            "Antojitos" -> imageHeader.setImageResource(R.drawable.antojitos)
            "Especialidades" -> imageHeader.setImageResource(R.drawable.especialidades)
            "Combinaciones" -> imageHeader.setImageResource(R.drawable.combinations)
            "Tortas" -> imageHeader.setImageResource(R.drawable.tortas)
            "Sopas" -> imageHeader.setImageResource(R.drawable.sopas)
            "Drinks" -> imageHeader.setImageResource(R.drawable.drinks)
        }

        var listView : ListView = findViewById(R.id.litview) as ListView
        var adaptador: AdaptadorProductos = AdaptadorProductos(this, menu)
        listView.adapter = adaptador

    }
    fun agregarProductos(option: String?) {
        when(option){

            "Antojitos" ->{
                menu.add(Product("Quesadillas", R.drawable.quesadillas, "Rellenas con su carne favorita...", 5.69))
                menu.add(Product("Huaraches", R.drawable.huaraches,"Tortilla gruesa...",11.49))
                menu.add(Product("Gringas", R.drawable.gringas,"Tortilla de harina...",8.39))
                menu.add(Product("Sincronizadas", R.drawable.sincronizadas,"Tortilla de harina rellena...",7.99))
                menu.add(Product("Sopes", R.drawable.sopes,"Tortilla gruesa cubierta...",3.99))
                menu.add(Product("Tostadas", R.drawable.tostadas,"Tortilla frita...",4.59))
            }

            "Especialidades" ->{
                menu.add(Product("Mojarra Frita", R.drawable.mojarra, "Tilapia frita con lechuga, cebolla, jitomate y aguacate", 17.99))
                menu.add(Product("Ceviche", R.drawable.ceviche, "Tilapia o camarón con limón, tomate, cebolla y aguacate", 6.99))
                menu.add(Product("Botana Camarones al Mojo de Ajo", R.drawable.botanacamarones, "Camarones salteados en salsa de ajo", 19.99))
            }


            "Combinaciones" ->{
                menu.add(Product("Taco Tradicional Combo", R.drawable.combinationtaco, "Tortilla de maíz con carne, servido con arroz y frijoles", 6.99))
                menu.add(Product("Mexican Burritos", R.drawable.burritos, "Burrito con carne, lechuga, jitomate y crema", 12.99))
                menu.add(Product("Los Portales Burritos", R.drawable.burritosportales, "Burrito grande con carne, frijoles y guacamole", 13.59))
                menu.add(Product("Cinco", R.drawable.cinco, "Plato con taco, enchilada, burrito, tostada y arroz", 9.99))
                menu.add(Product("Dos Amigos", R.drawable.dosamigos, "Dos tacos grandes con tu carne favorita", 9.99))
            }


            "Tortas" ->{
                menu.add(Product("Torta Regular", R.drawable.torta, "Con carne, lechuga, jitomate, cebolla, aguacate y crema", 12.99))
                menu.add(Product("Torta Milanesa", R.drawable.tortamilanesa, "Milanesa de res o pollo empanizada", 13.99))
                menu.add(Product("Torta Cubana", R.drawable.tortacubana, "Chorizo, carne asada, jamón, salchicha y queso", 13.99))
                menu.add(Product("Torta Mixta", R.drawable.tortamixta, "Chorizo, carne asada y salchicha", 13.99))
                menu.add(Product("Small Mexican Torta", R.drawable.smallmexican, "Torta pequeña con carne, lechuga y crema", 7.39))
            }


            "Sopas" ->{
                menu.add(Product("Pozole", R.drawable.pozole, "Disponible fines de semana", 5.99))
                menu.add(Product("Menudo", R.drawable.menudo, "Disponible de miércoles a domingo", 5.99))
                menu.add(Product("Caldo de Res", R.drawable.caldores, "Sopa tradicional de res", 5.99))
                menu.add(Product("Caldo de Camarón", R.drawable.caldocamaron, "Sopa caliente de camarón", 13.99))
                menu.add(Product("Sopa de Mariscos", R.drawable.sopamariscos, "Sopa de mariscos surtidos", 19.99))
            }


            "Drinks" ->{
                menu.add(Product("Michelada", R.drawable.michelada, "Cerveza preparada con limón y salsas", 3.75))
                menu.add(Product("Jarritos", R.drawable.jarritos, "Refresco mexicano de sabores", 5.75))
                menu.add(Product("Caguamas", R.drawable.caguama, "Cerveza tamaño grande", 5.75))
                menu.add(Product("Caguamas Micheladas", R.drawable.caguamamichelada, "Caguama preparada", 2.75))
                menu.add(Product("Charolazo", R.drawable.charolazo, "Charola con variedad de bebidas", 9.75))
                menu.add(Product("Cubeta Six", R.drawable.cubetasix, "Cubeta con seis cervezas", 9.75))
                menu.add(Product("Cubetazo", R.drawable.cubetazo, "Cubeta grande de cervezas", 9.75))
                menu.add(Product("Mexican Beer", R.drawable.mexicanbeer, "Cerveza mexicana", 2.75))
                menu.add(Product("Sodas", R.drawable.sodas, "Refrescos variados", 2.75))
            }

        }
    }

    private class AdaptadorProductos : BaseAdapter{
    var producto = ArrayList<Product>()
    var contexto: Context ?=null
    constructor(contexto:Context, producto: ArrayList<Product>){
        this.producto = producto
        this.contexto = contexto
    }

    override fun getCount(): Int {
        return  producto.size
    }

    override fun getItem(position: Int): Any? {
        return producto[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View? {
        var prod = producto[position]
        var inflador = LayoutInflater.from(contexto)
        var vista = inflador.inflate(R.layout.producto_view, null)

        var imagen = vista.findViewById(R.id.producto_img) as ImageView
        var nombre = vista.findViewById(R.id.producto_nombre) as TextView
        var desc = vista.findViewById(R.id.producto_desc) as TextView
        var precio = vista.findViewById(R.id.producto_precio) as TextView

        imagen.setImageResource(prod.image)
        nombre.setText(prod.name)
        desc.setText(prod.description)
        precio.setText("$${prod.price}")

        return vista
        }
    }
}

