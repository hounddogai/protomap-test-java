package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedAllocationSnapshotViews {
    private BatchedAllocationSnapshotViews() {}

    public static BatchedAllocationSnapshotView toBatchedAllocationSnapshotView(BatchedAllocationSnapshot item) {
        return new BatchedAllocationSnapshotView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getVersion()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedAllocationSnapshotView> toBatchedAllocationSnapshotViews(List<BatchedAllocationSnapshot> items) {
        List<BatchedAllocationSnapshotView> views = new ArrayList<>();
        for (BatchedAllocationSnapshot item : items) {
            views.add(toBatchedAllocationSnapshotView(item));
        }
        return views;
    }

    public static double sumBatchedAllocationSnapshotView(BatchedAllocationSnapshotView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedTaxRate + (double) parsedCapacity + (double) parsedVersion;
    }
}
