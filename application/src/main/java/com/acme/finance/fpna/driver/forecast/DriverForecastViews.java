package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverForecastViews {
    private DriverForecastViews() {}

    public static DriverForecastView toDriverForecastView(DriverForecast item) {
        return new DriverForecastView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverForecastView> toDriverForecastViews(List<DriverForecast> items) {
        List<DriverForecastView> views = new ArrayList<>();
        for (DriverForecast item : items) {
            views.add(toDriverForecastView(item));
        }
        return views;
    }

    public static double sumDriverForecastView(DriverForecastView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedCapacity + parsedExposure + parsedPrincipal;
    }
}
