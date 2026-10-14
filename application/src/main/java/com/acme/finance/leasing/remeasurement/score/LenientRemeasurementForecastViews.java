package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientRemeasurementForecastViews {
    private LenientRemeasurementForecastViews() {}

    public static LenientRemeasurementForecastView toLenientRemeasurementForecastView(LenientRemeasurementForecast item) {
        return new LenientRemeasurementForecastView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getTimezone(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientRemeasurementForecastView> toLenientRemeasurementForecastViews(List<LenientRemeasurementForecast> items) {
        List<LenientRemeasurementForecastView> views = new ArrayList<>();
        for (LenientRemeasurementForecast item : items) {
            views.add(toLenientRemeasurementForecastView(item));
        }
        return views;
    }

    public static double sumLenientRemeasurementForecastView(LenientRemeasurementForecastView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedDurationMinutes + (double) parsedGraceDays + parsedApprovalLimit;
    }
}
