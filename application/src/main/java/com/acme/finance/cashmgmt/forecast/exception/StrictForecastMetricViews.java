package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictForecastMetricViews {
    private StrictForecastMetricViews() {}

    public static StrictForecastMetricView toStrictForecastMetricView(StrictForecastMetric item) {
        return new StrictForecastMetricView(
                item.getCode(),
                item.getTitle(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                item.getDescription(),
                Integer.toString(item.getExpiresAt()),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictForecastMetricView> toStrictForecastMetricViews(List<StrictForecastMetric> items) {
        List<StrictForecastMetricView> views = new ArrayList<>();
        for (StrictForecastMetric item : items) {
            views.add(toStrictForecastMetricView(item));
        }
        return views;
    }

    public static double sumStrictForecastMetricView(StrictForecastMetricView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedRate + (double) parsedSequence + (double) parsedExpiresAt;
    }
}
