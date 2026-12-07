
package com.thebestvpn.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;

public class MainActivity extends Activity {

    int navy = Color.rgb(7, 18, 42);
    int cyan = Color.rgb(0, 210, 220);
    LinearLayout root;

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setPadding(12, 12, 12, 12);
        return t;
    }

    Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(cyan)
        );
        return b;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(24, 30, 24, 24);
        root.setBackgroundColor(navy);

        TextView logo = text("🛡", 55, cyan);
        root.addView(logo);

        TextView title = text("THE BEST VPN", 29, Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        root.addView(text(
            "YOUR SECURITY, OUR PRIORITY",
            13, cyan
        ));

        EditText email = new EditText(this);
        email.setHint("Adresse e-mail");
        email.setSingleLine(true);
        email.setTextColor(Color.WHITE);
        email.setHintTextColor(Color.LTGRAY);
        root.addView(email);

        EditText password = new EditText(this);
        password.setHint("Mot de passe");
        password.setSingleLine(true);
        password.setInputType(129);
        password.setTextColor(Color.WHITE);
        password.setHintTextColor(Color.LTGRAY);
        root.addView(password);

        Button login = button("SE CONNECTER");
        root.addView(login);

        root.addView(text("TABLEAU DE BORD CLIENT", 20, cyan));

        root.addView(text(
            "Serveur : En attente de configuration",
            15, Color.WHITE
        ));

        root.addView(text(
            "Forfait : À configurer",
            15, Color.WHITE
        ));

        root.addView(text(
            "Expiration : À configurer",
            15, Color.WHITE
        ));

        Button connect = button("SE CONNECTER AU VPN");
        root.addView(connect);

        TextView status = text(
            "Service VPN non configuré",
            14, Color.YELLOW
        );
        root.addView(status);

        login.setOnClickListener(v ->
            status.setText("Connexion du compte à configurer")
        );

        connect.setOnClickListener(v ->
            status.setText("Moteur VPN et serveur à configurer")
        );

        setContentView(root);
    }
}
