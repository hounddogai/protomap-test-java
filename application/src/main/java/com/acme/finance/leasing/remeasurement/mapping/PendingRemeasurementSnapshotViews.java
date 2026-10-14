package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingRemeasurementSnapshotViews {
    private PendingRemeasurementSnapshotViews() {}

    public static PendingRemeasurementSnapshotView toPendingRemeasurementSnapshotView(PendingRemeasurementSnapshot item) {
        return new PendingRemeasurementSnapshotView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getReviewer(),
                Text.truncate(item.getSummary(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingRemeasurementSnapshotView> toPendingRemeasurementSnapshotViews(List<PendingRemeasurementSnapshot> items) {
        List<PendingRemeasurementSnapshotView> views = new ArrayList<>();
        for (PendingRemeasurementSnapshot item : items) {
            views.add(toPendingRemeasurementSnapshotView(item));
        }
        return views;
    }

    public static double sumPendingRemeasurementSnapshotView(PendingRemeasurementSnapshotView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedRate + parsedExposure + parsedInterestRate;
    }
}
