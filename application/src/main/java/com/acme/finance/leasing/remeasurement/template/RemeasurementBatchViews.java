package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementBatchViews {
    private RemeasurementBatchViews() {}

    public static RemeasurementBatchView toRemeasurementBatchView(RemeasurementBatch item) {
        return new RemeasurementBatchView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getLabel(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementBatchView> toRemeasurementBatchViews(List<RemeasurementBatch> items) {
        List<RemeasurementBatchView> views = new ArrayList<>();
        for (RemeasurementBatch item : items) {
            views.add(toRemeasurementBatchView(item));
        }
        return views;
    }

    public static double sumRemeasurementBatchView(RemeasurementBatchView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
