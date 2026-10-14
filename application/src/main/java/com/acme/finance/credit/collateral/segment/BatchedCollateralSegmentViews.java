package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCollateralSegmentViews {
    private BatchedCollateralSegmentViews() {}

    public static BatchedCollateralSegmentView toBatchedCollateralSegmentView(BatchedCollateralSegment item) {
        return new BatchedCollateralSegmentView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getRevision()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCollateralSegmentView> toBatchedCollateralSegmentViews(List<BatchedCollateralSegment> items) {
        List<BatchedCollateralSegmentView> views = new ArrayList<>();
        for (BatchedCollateralSegment item : items) {
            views.add(toBatchedCollateralSegmentView(item));
        }
        return views;
    }

    public static double sumBatchedCollateralSegmentView(BatchedCollateralSegmentView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedExpiresAt + (double) parsedPriority + (double) parsedRetries;
    }
}
