package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedEliminationVarianceViews {
    private BatchedEliminationVarianceViews() {}

    public static BatchedEliminationVarianceView toBatchedEliminationVarianceView(BatchedEliminationVariance item) {
        return new BatchedEliminationVarianceView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedEliminationVarianceView> toBatchedEliminationVarianceViews(List<BatchedEliminationVariance> items) {
        List<BatchedEliminationVarianceView> views = new ArrayList<>();
        for (BatchedEliminationVariance item : items) {
            views.add(toBatchedEliminationVarianceView(item));
        }
        return views;
    }

    public static double sumBatchedEliminationVarianceView(BatchedEliminationVarianceView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedApprovalLimit + parsedExposure + parsedBudget;
    }
}
