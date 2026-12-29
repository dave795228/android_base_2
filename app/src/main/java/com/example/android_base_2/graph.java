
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
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

public class graph extends View {

    private Bitmap b;
    private Paint p;

    float xText, yText;
    float x1, x2, y1, y2;

    float tailleTexte = 0;

    private int pencheH, pencheV, penche;

    Sensor accelerometre;
    SensorManager m;

    Handler timerHandler = new Handler();

    Runnable updateTimerThread = new Runnable() {
        public void run() {
            timerHandler.postDelayed(this, 100);

            if (tailleTexte < 80) {
                tailleTexte += 2;
            }

            invalidate();
        }
    };

    final SensorEventListener mSensorEventListener =
            new SensorEventListener() {

                @Override
                public void onAccuracyChanged(Sensor sensor, int accuracy) {
                }

                @Override
                public void onSensorChanged(SensorEvent sensorEvent) {
                    pencheH = -(int)(sensorEvent.values[0]);
                    pencheV = (int)(sensorEvent.values[1]);

                    penche = pencheH * pencheH + pencheV * pencheV;

                    Log.i("accelerometre", "Horizontal : " + pencheH);
                    Log.i("accelerometre", "Vertical : " + pencheV);
                    Log.i("accelerometre", "Inclinaison : " + penche);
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

        m = (SensorManager) context.getSystemService(
                Context.SENSOR_SERVICE
        );

        accelerometre = m.getDefaultSensor(
                Sensor.TYPE_ACCELEROMETER
        );

        if (accelerometre != null) {
            m.registerListener(
                    mSensorEventListener,
                    accelerometre,
                    SensorManager.SENSOR_DELAY_UI
            );
        }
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

        float dx, dy;
        String direction;

        switch (event.getAction()) {

            case MotionEvent.ACTION_DOWN:
                x1 = event.getX();
                y1 = event.getY();

                Log.i("pacman", "appuyé");
                break;

            case MotionEvent.ACTION_UP:

                x2 = event.getX();
                y2 = event.getY();

                dx = x2 - x1;
                dy = y2 - y1;

                if (Math.abs(dx) > Math.abs(dy)) {

                    if (dx > 0)
                        direction = "right";
                    else
                        direction = "left";

                } else {

                    if (dy > 0)
                        direction = "down";
                    else
                        direction = "up";
                }

                Log.i("pacman", "lâché " + direction);
                Log.i("pacman", "dx = " + dx + "; dy = " + dy);

                break;
        }

        invalidate();
        return true;
    }
}
