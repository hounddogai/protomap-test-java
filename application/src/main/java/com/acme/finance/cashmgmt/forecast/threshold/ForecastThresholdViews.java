package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastThresholdViews {
    private ForecastThresholdViews() {}

    public static ForecastThresholdView toForecastThresholdView(ForecastThreshold item) {
        return new ForecastThresholdView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getEntityCode(), 64),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getLedgerCode(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastThresholdView> toForecastThresholdViews(List<ForecastThreshold> items) {
        List<ForecastThresholdView> views = new ArrayList<>();
        for (ForecastThreshold item : items) {
            views.add(toForecastThresholdView(item));
        }
        return views;
    }

    public static double sumForecastThresholdView(ForecastThresholdView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedCreatedAt + (double) parsedBatchSize + parsedMargin;
    }
}
