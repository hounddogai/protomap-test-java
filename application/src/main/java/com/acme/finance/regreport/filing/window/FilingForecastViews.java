package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingForecastViews {
    private FilingForecastViews() {}

    public static FilingForecastView toFilingForecastView(FilingForecast item) {
        return new FilingForecastView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getExpiresAt()),
                item.getContactEmail(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getVersion()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingForecastView> toFilingForecastViews(List<FilingForecast> items) {
        List<FilingForecastView> views = new ArrayList<>();
        for (FilingForecast item : items) {
            views.add(toFilingForecastView(item));
        }
        return views;
    }

    public static double sumFilingForecastView(FilingForecastView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedCreatedAt + (double) parsedExpiresAt + (double) parsedDurationMinutes;
    }
}
