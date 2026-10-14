package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedEliminationClaimViews {
    private BatchedEliminationClaimViews() {}

    public static BatchedEliminationClaimView toBatchedEliminationClaimView(BatchedEliminationClaim item) {
        return new BatchedEliminationClaimView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedEliminationClaimView> toBatchedEliminationClaimViews(List<BatchedEliminationClaim> items) {
        List<BatchedEliminationClaimView> views = new ArrayList<>();
        for (BatchedEliminationClaim item : items) {
            views.add(toBatchedEliminationClaimView(item));
        }
        return views;
    }

    public static double sumBatchedEliminationClaimView(BatchedEliminationClaimView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedCeiling + parsedWeight;
    }
}
