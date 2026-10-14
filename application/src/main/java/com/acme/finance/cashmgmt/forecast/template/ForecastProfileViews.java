package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastProfileViews {
    private ForecastProfileViews() {}

    public static ForecastProfileView toForecastProfileView(ForecastProfile item) {
        return new ForecastProfileView(
                item.getCode(),
                item.getLabel(),
                item.getReviewer(),
                item.getName(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastProfileView> toForecastProfileViews(List<ForecastProfile> items) {
        List<ForecastProfileView> views = new ArrayList<>();
        for (ForecastProfile item : items) {
            views.add(toForecastProfileView(item));
        }
        return views;
    }

    public static double sumForecastProfileView(ForecastProfileView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return parsedWeight + parsedPrincipal + parsedCeiling;
    }
}
