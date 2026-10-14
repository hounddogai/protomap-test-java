package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveScheduleForecastViews {
    private AdaptiveScheduleForecastViews() {}

    public static AdaptiveScheduleForecastView toAdaptiveScheduleForecastView(AdaptiveScheduleForecast item) {
        return new AdaptiveScheduleForecastView(
                item.getCode(),
                item.getName(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isArchived()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveScheduleForecastView> toAdaptiveScheduleForecastViews(List<AdaptiveScheduleForecast> items) {
        List<AdaptiveScheduleForecastView> views = new ArrayList<>();
        for (AdaptiveScheduleForecast item : items) {
            views.add(toAdaptiveScheduleForecastView(item));
        }
        return views;
    }

    public static double sumAdaptiveScheduleForecastView(AdaptiveScheduleForecastView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedFloorValue + (double) parsedDurationMinutes;
    }
}
