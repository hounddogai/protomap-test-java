package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastCycleViews {
    private ForecastCycleViews() {}

    public static ForecastCycleView toForecastCycleView(ForecastCycle item) {
        return new ForecastCycleView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 120),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCapacity()),
                item.getSource(),
                Integer.toString(item.getCreatedAt()),
                item.getTimezone(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastCycleView> toForecastCycleViews(List<ForecastCycle> items) {
        List<ForecastCycleView> views = new ArrayList<>();
        for (ForecastCycle item : items) {
            views.add(toForecastCycleView(item));
        }
        return views;
    }

    public static double sumForecastCycleView(ForecastCycleView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedAttempts + (double) parsedVersion + parsedRatio;
    }
}
