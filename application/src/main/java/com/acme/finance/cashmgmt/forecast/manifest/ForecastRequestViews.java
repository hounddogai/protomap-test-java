package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastRequestViews {
    private ForecastRequestViews() {}

    public static ForecastRequestView toForecastRequestView(ForecastRequest item) {
        return new ForecastRequestView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getOwnerId(),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastRequestView> toForecastRequestViews(List<ForecastRequest> items) {
        List<ForecastRequestView> views = new ArrayList<>();
        for (ForecastRequest item : items) {
            views.add(toForecastRequestView(item));
        }
        return views;
    }

    public static double sumForecastRequestView(ForecastRequestView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedScore = Double.parseDouble(view.score());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedMaximum + parsedScore + parsedCost;
    }
}
