package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackValidationSnapshotViews {
    private FallbackValidationSnapshotViews() {}

    public static FallbackValidationSnapshotView toFallbackValidationSnapshotView(FallbackValidationSnapshot item) {
        return new FallbackValidationSnapshotView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getLedgerCode(),
                Integer.toString(item.getValueDate()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackValidationSnapshotView> toFallbackValidationSnapshotViews(List<FallbackValidationSnapshot> items) {
        List<FallbackValidationSnapshotView> views = new ArrayList<>();
        for (FallbackValidationSnapshot item : items) {
            views.add(toFallbackValidationSnapshotView(item));
        }
        return views;
    }

    public static double sumFallbackValidationSnapshotView(FallbackValidationSnapshotView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedBatchSize + (double) parsedQuantity + parsedAmount;
    }
}
