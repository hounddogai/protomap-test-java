package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastOverrideViews {
    private ForecastOverrideViews() {}

    public static ForecastOverrideView toForecastOverrideView(ForecastOverride item) {
        return new ForecastOverrideView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastOverrideView> toForecastOverrideViews(List<ForecastOverride> items) {
        List<ForecastOverrideView> views = new ArrayList<>();
        for (ForecastOverride item : items) {
            views.add(toForecastOverrideView(item));
        }
        return views;
    }

    public static double sumForecastOverrideView(ForecastOverrideView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedPrincipal + parsedThreshold + parsedCost;
    }
}
