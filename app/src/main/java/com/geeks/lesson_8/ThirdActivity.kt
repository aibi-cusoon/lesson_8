package com.geeks.lesson_8

import com.geeks.lesson_8.R
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView
import com.geeks.lesson_8.databinding.ActivityThirdBinding


class ThirdActivity : AppCompatActivity() {

    var binding: ActivityThirdBinding? = null
    var foodArrayList: ArrayList<Food?>? = null
    var burgerArrayList: ArrayList<Burgers?>? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding!!.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding!!.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        foodArrayList = ArrayList<Food?>()

        val food1: Food = Food(
            "Burger",
            "https://cdn3.iconfinder.com/data/icons/food-drinks-line-art-1/128/cheeseburger-1024.png"
        )
        val food2: Food = Food(
            "Pizza",
            "https://cdn0.iconfinder.com/data/icons/food-and-drink-outline-2/32/food_and_drink_for_nount-28-512.png"
        )
        val food3: Food =
            Food("Chicken", "https://cdn1.iconfinder.com/data/icons/food-6/512/food_8-512.png")
        val food4: Food = Food(
            "Salad",
            "https://cdn3.iconfinder.com/data/icons/miscellaneous-81line/128/salad_vegetable_plate_leaf_menu_diet_healthy_editable_food_fresh_fruits_green_-512.png"
        )
        val food5: Food = Food(
            "Drinks",
            "https://i.pinimg.com/originals/3b/88/41/3b8841d6f1283aeb9aec1fe1e67f057e.png"
        )

        foodArrayList!!.add(food1)
        foodArrayList!!.add(food2)
        foodArrayList!!.add(food3)
        foodArrayList!!.add(food4)
        foodArrayList!!.add(food5)

        val recyclerView = binding!!.foodRecycle

        val layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerView.setLayoutManager(layoutManager)

        val myAdapter: MyAdapter = MyAdapter(foodArrayList)
        recyclerView.setAdapter(myAdapter)

        val snapHelper = PagerSnapHelper()
        snapHelper.attachToRecyclerView(recyclerView)


        burgerArrayList = ArrayList<Burgers?>()

        val burger1: Burgers = Burgers(
            "Salad Burger",
            "https://wallpapers.com/images/hd/burger-king-garden-salad-png-05212024-0oslen2bvxi7ydf7.png",
            "$12"
        )
        val burger2: Burgers = Burgers(
            "Chicken Burger",
            "https://wallpapers.com/images/hd/crispy_-chicken_-sandwich_-deluxe-iepu2t9w3lqd76gl.png",
            "$15"
        )
        val burger3: Burgers = Burgers(
            "Beef Burger",
            "https://png.pngtree.com/png-vector/20240513/ourmid/pngtree-snapshot-of-beef-burger-png-image_12449699.png",
            "$16"
        )
        val burger4: Burgers = Burgers(
            "Fish Burger",
            "https://wallpapers.com/images/hd/fish-burger-with-tartar-sauce-png-05242024-850ikrtyy0pu249x.png",
            "$13"
        )


        burgerArrayList!!.add(burger1)
        burgerArrayList!!.add(burger2)
        burgerArrayList!!.add(burger3)
        burgerArrayList!!.add(burger4)

        val recyclerView1 = binding!!.burgerRecycle

        val layoutManager1 =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerView1.setLayoutManager(layoutManager1)

        val burgerAdapter: BurgerAdapter = BurgerAdapter(burgerArrayList)
        recyclerView1.setAdapter(burgerAdapter)

        val snapHelper1 = PagerSnapHelper()
        snapHelper1.attachToRecyclerView(recyclerView1)
    }
}