package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedForecastBatchViews {
    private WeightedForecastBatchViews() {}

    public static WeightedForecastBatchView toWeightedForecastBatchView(WeightedForecastBatch item) {
        return new WeightedForecastBatchView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getCreatedAt()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedForecastBatchView> toWeightedForecastBatchViews(List<WeightedForecastBatch> items) {
        List<WeightedForecastBatchView> views = new ArrayList<>();
        for (WeightedForecastBatch item : items) {
            views.add(toWeightedForecastBatchView(item));
        }
        return views;
    }

    public static double sumWeightedForecastBatchView(WeightedForecastBatchView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedStartsAt + (double) parsedCreatedAt;
    }
}
