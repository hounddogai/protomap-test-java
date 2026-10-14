package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackTaxLotForecastViews {
    private FallbackTaxLotForecastViews() {}

    public static FallbackTaxLotForecastView toFallbackTaxLotForecastView(FallbackTaxLotForecast item) {
        return new FallbackTaxLotForecastView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getDurationMinutes()),
                item.getOwnerId(),
                item.getCurrency(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getVersion()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackTaxLotForecastView> toFallbackTaxLotForecastViews(List<FallbackTaxLotForecast> items) {
        List<FallbackTaxLotForecastView> views = new ArrayList<>();
        for (FallbackTaxLotForecast item : items) {
            views.add(toFallbackTaxLotForecastView(item));
        }
        return views;
    }

    public static double sumFallbackTaxLotForecastView(FallbackTaxLotForecastView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedCapacity + parsedMinimum + (double) parsedDurationMinutes;
    }
}
