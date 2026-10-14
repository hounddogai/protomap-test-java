package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRemeasurementCheckpointViews {
    private CappedRemeasurementCheckpointViews() {}

    public static CappedRemeasurementCheckpointView toCappedRemeasurementCheckpointView(CappedRemeasurementCheckpoint item) {
        return new CappedRemeasurementCheckpointView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedRemeasurementCheckpointView> toCappedRemeasurementCheckpointViews(List<CappedRemeasurementCheckpoint> items) {
        List<CappedRemeasurementCheckpointView> views = new ArrayList<>();
        for (CappedRemeasurementCheckpoint item : items) {
            views.add(toCappedRemeasurementCheckpointView(item));
        }
        return views;
    }

    public static double sumCappedRemeasurementCheckpointView(CappedRemeasurementCheckpointView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedMinimum + parsedMargin;
    }
}
