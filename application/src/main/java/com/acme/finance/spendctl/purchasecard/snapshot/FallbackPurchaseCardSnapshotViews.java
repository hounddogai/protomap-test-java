package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPurchaseCardSnapshotViews {
    private FallbackPurchaseCardSnapshotViews() {}

    public static FallbackPurchaseCardSnapshotView toFallbackPurchaseCardSnapshotView(FallbackPurchaseCardSnapshot item) {
        return new FallbackPurchaseCardSnapshotView(
                item.getCode(),
                item.getLabel(),
                item.getTimezone(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPurchaseCardSnapshotView> toFallbackPurchaseCardSnapshotViews(List<FallbackPurchaseCardSnapshot> items) {
        List<FallbackPurchaseCardSnapshotView> views = new ArrayList<>();
        for (FallbackPurchaseCardSnapshot item : items) {
            views.add(toFallbackPurchaseCardSnapshotView(item));
        }
        return views;
    }

    public static double sumFallbackPurchaseCardSnapshotView(FallbackPurchaseCardSnapshotView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedTenorDays + (double) parsedQuantity + (double) parsedSequence;
    }
}
