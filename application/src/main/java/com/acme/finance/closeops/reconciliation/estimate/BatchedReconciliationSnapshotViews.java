package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedReconciliationSnapshotViews {
    private BatchedReconciliationSnapshotViews() {}

    public static BatchedReconciliationSnapshotView toBatchedReconciliationSnapshotView(BatchedReconciliationSnapshot item) {
        return new BatchedReconciliationSnapshotView(
                item.getCode(),
                item.getName(),
                item.getNotes(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedReconciliationSnapshotView> toBatchedReconciliationSnapshotViews(List<BatchedReconciliationSnapshot> items) {
        List<BatchedReconciliationSnapshotView> views = new ArrayList<>();
        for (BatchedReconciliationSnapshot item : items) {
            views.add(toBatchedReconciliationSnapshotView(item));
        }
        return views;
    }

    public static double sumBatchedReconciliationSnapshotView(BatchedReconciliationSnapshotView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedThreshold + parsedMinimum;
    }
}
