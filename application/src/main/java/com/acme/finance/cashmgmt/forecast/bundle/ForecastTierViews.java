package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastTierViews {
    private ForecastTierViews() {}

    public static ForecastTierView toForecastTierView(ForecastTier item) {
        return new ForecastTierView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getCreatedAt()),
                item.getLedgerCode(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getExternalRef(), 64),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastTierView> toForecastTierViews(List<ForecastTier> items) {
        List<ForecastTierView> views = new ArrayList<>();
        for (ForecastTier item : items) {
            views.add(toForecastTierView(item));
        }
        return views;
    }

    public static double sumForecastTierView(ForecastTierView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedScore = Double.parseDouble(view.score());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedCreatedAt + parsedScore + (double) parsedDurationMinutes;
    }
}
