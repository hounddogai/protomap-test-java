package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingForecastViews {
    private FilingForecastViews() {}

    public static FilingForecastView toFilingForecastView(FilingForecast item) {
        return new FilingForecastView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                item.getCountry(),
                Integer.toString(item.getAttempts()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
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
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedAttempts + parsedFloorValue + parsedPrincipal;
    }
}
