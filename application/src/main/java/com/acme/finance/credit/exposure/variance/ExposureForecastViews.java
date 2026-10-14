package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureForecastViews {
    private ExposureForecastViews() {}

    public static ExposureForecastView toExposureForecastView(ExposureForecast item) {
        return new ExposureForecastView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureForecastView> toExposureForecastViews(List<ExposureForecast> items) {
        List<ExposureForecastView> views = new ArrayList<>();
        for (ExposureForecast item : items) {
            views.add(toExposureForecastView(item));
        }
        return views;
    }

    public static double sumExposureForecastView(ExposureForecastView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedBookingDate + (double) parsedGraceDays;
    }
}
