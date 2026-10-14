package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastPolicyViews {
    private ForecastPolicyViews() {}

    public static ForecastPolicyView toForecastPolicyView(ForecastPolicy item) {
        return new ForecastPolicyView(
                item.getCode(),
                item.getTitle(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastPolicyView> toForecastPolicyViews(List<ForecastPolicy> items) {
        List<ForecastPolicyView> views = new ArrayList<>();
        for (ForecastPolicy item : items) {
            views.add(toForecastPolicyView(item));
        }
        return views;
    }

    public static double sumForecastPolicyView(ForecastPolicyView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedMinimum + (double) parsedAttempts + parsedFloorValue;
    }
}
