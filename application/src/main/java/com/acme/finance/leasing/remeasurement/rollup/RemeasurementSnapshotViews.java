package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementSnapshotViews {
    private RemeasurementSnapshotViews() {}

    public static RemeasurementSnapshotView toRemeasurementSnapshotView(RemeasurementSnapshot item) {
        return new RemeasurementSnapshotView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getValueDate()),
                item.getTitle(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RemeasurementSnapshotView> toRemeasurementSnapshotViews(List<RemeasurementSnapshot> items) {
        List<RemeasurementSnapshotView> views = new ArrayList<>();
        for (RemeasurementSnapshot item : items) {
            views.add(toRemeasurementSnapshotView(item));
        }
        return views;
    }

    public static double sumRemeasurementSnapshotView(RemeasurementSnapshotView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedGraceDays + parsedRatio + parsedScore;
    }
}
