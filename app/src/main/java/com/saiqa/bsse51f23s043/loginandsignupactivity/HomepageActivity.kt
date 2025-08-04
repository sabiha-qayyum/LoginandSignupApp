package com.saiqa.bsse51f23s043.loginandsignupactivity

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
import com.google.firebase.auth.FirebaseAuth

class HomepageActivity : AppCompatActivity() {
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var drawerToggle: ActionBarDrawerToggle
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_homepage)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    firebaseAuth=FirebaseAuth.getInstance()
        drawerLayout=findViewById<DrawerLayout>(R.id.main)
        val navigationView=findViewById<NavigationView>(R.id.navigation)
        val toolbar=findViewById<Toolbar>(R.id.toolbar)

        setSupportActionBar(toolbar)
        drawerToggle=ActionBarDrawerToggle(this,drawerLayout, toolbar,R.string.OpenDrawer,R.string.CloseDrawer)
        drawerLayout.addDrawerListener(drawerToggle)
        drawerToggle.syncState()
        val headerView = navigationView.getHeaderView(0)
        val headerTitle = headerView.findViewById<TextView>(R.id.header_title)
navigationView.setNavigationItemSelectedListener { item->
when(item.itemId)
{
    R.id.home-> {
        supportFragmentManager.beginTransaction().replace(R.id.container,HomeFragment())
            .commit()
        headerTitle.text="Home"
        true
    }
    R.id.message-> {
        supportFragmentManager.beginTransaction().replace(R.id.container,MessageFragment())
            .commit()
        headerTitle.text = "Messages"
        true
    }
    R.id.sync-> {
        supportFragmentManager.beginTransaction().replace(R.id.container,SyncFragment())
            .commit()
        headerTitle.text = "Sync"
        true
    }
    R.id.trash-> {
        supportFragmentManager.beginTransaction().replace(R.id.container,TrashFragment())
            .commit()
        headerTitle.text = "Trash"
        true
    }
    R.id.setting-> {
        supportFragmentManager.beginTransaction().replace(R.id.container,SettingFragment())
            .commit()
        headerTitle.text = "Setting"
        true
    }
    R.id.logout-> {


        firebaseAuth.signOut()
        val editor = getSharedPreferences("login", MODE_PRIVATE).edit()
        editor.clear()
        editor.apply()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags=Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)

true
}
    R.id.send-> {
    supportFragmentManager.beginTransaction().replace(R.id.container,SendFragment())
        .commit()
        headerTitle.text = "Send"
    true
}
    R.id.share-> {
        supportFragmentManager.beginTransaction().replace(R.id.container,ShareFragment())
            .commit()
        headerTitle.text = "Share"
        true
    }

    else->false
}

drawerLayout.closeDrawer(GravityCompat.START)
    true
}
    }

}