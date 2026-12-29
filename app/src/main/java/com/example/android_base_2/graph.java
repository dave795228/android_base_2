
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
import android.view.MotionEvent;
import android.widget.Toast;
import android.os.Handler;
import android.util.Log;

public class graph extends View {

    private Bitmap b;
    private Paint p;

    float xText, yText;
    float x1, x2, y1, y2;

    float tailleTexte = 0;

    // Partie Timer
    Handler timerHandler = new Handler();

    Runnable updateTimerThread = new Runnable() {
        public void run() {
            timerHandler.postDelayed(this, 100);

            // Faire grandir le texte
            if (tailleTexte < 80) {
                tailleTexte += 2;
            }

            invalidate();
        }
    };

    public graph(Context context, AttributeSet attrs) {
        super(context, attrs);

        setXYText(600, 600);

        b = BitmapFactory.decodeResource(
                getResources(),
                R.drawable.superman
        );

        p = new Paint();

        timerHandler.postDelayed(updateTimerThread, 10);
    }

    public void setXYText(float x, float y) {
        xText = x;
        yText = y;
    }

    @Override
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        p.setColor(Color.BLACK);
        p.setStyle(Paint.Style.FILL);
        canvas.drawRect(0, 0, getWidth(), getHeight(), p);

        p.setColor(Color.GREEN);
        p.setTextSize(tailleTexte);
        p.setTextAlign(Paint.Align.CENTER);

        canvas.drawText("Bonjour MONDE", xText, yText, p);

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
    public boolean onTouchEvent(MotionEvent event) {

        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            xText = event.getX();
            yText = event.getY();

            invalidate();
            return true;
        }

        return true;
    }
}
