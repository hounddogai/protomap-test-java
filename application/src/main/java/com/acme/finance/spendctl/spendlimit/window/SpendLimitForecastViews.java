package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitForecastViews {
    private SpendLimitForecastViews() {}

    public static SpendLimitForecastView toSpendLimitForecastView(SpendLimitForecast item) {
        return new SpendLimitForecastView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitForecastView> toSpendLimitForecastViews(List<SpendLimitForecast> items) {
        List<SpendLimitForecastView> views = new ArrayList<>();
        for (SpendLimitForecast item : items) {
            views.add(toSpendLimitForecastView(item));
        }
        return views;
    }

    public static double sumSpendLimitForecastView(SpendLimitForecastView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedBatchSize + (double) parsedWindowDays + (double) parsedExpiresAt;
    }
}
