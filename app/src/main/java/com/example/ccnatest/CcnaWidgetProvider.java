package com.example.ccnatest;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.RemoteViews;
import java.util.Random;

public class CcnaWidgetProvider extends AppWidgetProvider {

    private static final String ACTION_CLICK = "com.example.ccnatest.WIDGET_CLICK";

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId);
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (ACTION_CLICK.equals(intent.getAction())) {
            int appWidgetId = intent.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID);
            if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID) {

                SharedPreferences prefs = context.getSharedPreferences("FlashcardPrefs", Context.MODE_PRIVATE);
                boolean isShowingAnswer = prefs.getBoolean("answer_" + appWidgetId, false);

                if (isShowingAnswer) {
                    int newIndex = new Random().nextInt(CardDatabase.FLASHCARDS.length);
                    prefs.edit()
                            .putBoolean("answer_" + appWidgetId, false)
                            .putInt("card_" + appWidgetId, newIndex)
                            .apply();
                } else {
                    prefs.edit().putBoolean("answer_" + appWidgetId, true).apply();
                }

                updateWidget(context, AppWidgetManager.getInstance(context), appWidgetId);
            }
        }
    }

    private void updateWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        SharedPreferences prefs = context.getSharedPreferences("FlashcardPrefs", Context.MODE_PRIVATE);

        if (!prefs.contains("card_" + appWidgetId)) {
            prefs.edit().putInt("card_" + appWidgetId, new Random().nextInt(CardDatabase.FLASHCARDS.length)).apply();
        }

        int cardIndex = prefs.getInt("card_" + appWidgetId, 0);
        boolean isShowingAnswer = prefs.getBoolean("answer_" + appWidgetId, false);

        String kifejezes = CardDatabase.FLASHCARDS[cardIndex][0];
        String definicio = CardDatabase.FLASHCARDS[cardIndex][1];

        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.ccna_widget);
        views.setTextViewText(R.id.tv_keyword, kifejezes);
        views.setTextViewText(R.id.tv_description, definicio);

        if (isShowingAnswer) {
            views.setViewVisibility(R.id.tv_description, View.VISIBLE);
            views.setViewVisibility(R.id.layout_hidden_answer, View.GONE);
            views.setTextViewText(R.id.tv_hint, "🔄 Koppints az új kártyához");
        } else {
            views.setViewVisibility(R.id.tv_description, View.GONE);
            views.setViewVisibility(R.id.layout_hidden_answer, View.VISIBLE);
            views.setTextViewText(R.id.tv_hint, "👀 Koppints a felfedéshez");
        }


        Intent clickIntent = new Intent(context, CcnaWidgetProvider.class);
        clickIntent.setAction(ACTION_CLICK);
        clickIntent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context, appWidgetId, clickIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        views.setOnClickPendingIntent(R.id.widget_root, pendingIntent);
        appWidgetManager.updateAppWidget(appWidgetId, views);

    }
}