
package com.example.android_base_2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;


public class graph extends View {

    private Bitmap b;
    private Paint p;

    public graph(Context context, AttributeSet attrs) {
        super(context, attrs);

        // Chargement de l'image
        b = BitmapFactory.decodeResource(
                getResources(),
                R.drawable.superman
        );

        p = new Paint();
    }

    @Override
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Dessin du rectangle noir
        p.setColor(Color.BLACK);
        p.setStyle(Paint.Style.FILL);

        canvas.drawRect(0, 0, getWidth(), getHeight(), p);

        // Affichage du texte vert
        p.setColor(Color.GREEN);
        p.setTextSize(40);
        p.setTextAlign(Paint.Align.CENTER);

        canvas.drawText(
                "Bonjour MONDE",
                getWidth() / 2f,
                getHeight() / 2f,
                p
        );

        // Affichage de l'image à la position (200,200)
        // avec une taille de 200 x 200 pixels
        if (b != null) {
            canvas.drawBitmap(
                    b,
                    null,
                    new Rect(100, 100, 1000, 1000),
                    p
            );
        }
    }
    public void afficherMessage() {

        Toast.makeText(
                getContext(),
                "Il faut saisir une heure",
                Toast.LENGTH_SHORT
        ).show();

    }
    @Override
    public boolean onTouchEvent(android.view.MotionEvent event) {

        if (event.getAction() == android.view.MotionEvent.ACTION_DOWN) {
            afficherMessage();
            return true;
        }

        return true;
    }

}
