package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingCashPositionForecastViews {
    private RollingCashPositionForecastViews() {}

    public static RollingCashPositionForecastView toRollingCashPositionForecastView(RollingCashPositionForecast item) {
        return new RollingCashPositionForecastView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getSegment(),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingCashPositionForecastView> toRollingCashPositionForecastViews(List<RollingCashPositionForecast> items) {
        List<RollingCashPositionForecastView> views = new ArrayList<>();
        for (RollingCashPositionForecast item : items) {
            views.add(toRollingCashPositionForecastView(item));
        }
        return views;
    }

    public static double sumRollingCashPositionForecastView(RollingCashPositionForecastView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedCreatedAt + parsedWeight + parsedFxRate;
    }
}
