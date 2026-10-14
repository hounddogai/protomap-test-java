package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementForecastViews {
    private RemeasurementForecastViews() {}

    public static RemeasurementForecastView toRemeasurementForecastView(RemeasurementForecast item) {
        return new RemeasurementForecastView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Text.truncate(item.getRegion(), 40),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getOwnerId(), 64),
                item.getSource(),
                Text.truncate(item.getExternalRef(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementForecastView> toRemeasurementForecastViews(List<RemeasurementForecast> items) {
        List<RemeasurementForecastView> views = new ArrayList<>();
        for (RemeasurementForecast item : items) {
            views.add(toRemeasurementForecastView(item));
        }
        return views;
    }

    public static double sumRemeasurementForecastView(RemeasurementForecastView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedRate + parsedApprovalLimit + parsedMargin;
    }
}
