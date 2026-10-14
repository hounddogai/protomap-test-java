package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedReconciliationForecastViews {
    private BatchedReconciliationForecastViews() {}

    public static BatchedReconciliationForecastView toBatchedReconciliationForecastView(BatchedReconciliationForecast item) {
        return new BatchedReconciliationForecastView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getNotes(), 80),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getUnit(), 64),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedReconciliationForecastView> toBatchedReconciliationForecastViews(List<BatchedReconciliationForecast> items) {
        List<BatchedReconciliationForecastView> views = new ArrayList<>();
        for (BatchedReconciliationForecast item : items) {
            views.add(toBatchedReconciliationForecastView(item));
        }
        return views;
    }

    public static double sumBatchedReconciliationForecastView(BatchedReconciliationForecastView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return parsedCost + (double) parsedDurationMinutes + (double) parsedUpdatedAt;
    }
}
