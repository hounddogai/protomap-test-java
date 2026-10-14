package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnThresholdViews {
    private StatutoryReturnThresholdViews() {}

    public static StatutoryReturnThresholdView toStatutoryReturnThresholdView(StatutoryReturnThreshold item) {
        return new StatutoryReturnThresholdView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getEntityCode(), 64),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnThresholdView> toStatutoryReturnThresholdViews(List<StatutoryReturnThreshold> items) {
        List<StatutoryReturnThresholdView> views = new ArrayList<>();
        for (StatutoryReturnThreshold item : items) {
            views.add(toStatutoryReturnThresholdView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnThresholdView(StatutoryReturnThresholdView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedWindowDays + (double) parsedDurationMinutes + parsedFxRate;
    }
}
