package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedEliminationPolicyViews {
    private BatchedEliminationPolicyViews() {}

    public static BatchedEliminationPolicyView toBatchedEliminationPolicyView(BatchedEliminationPolicy item) {
        return new BatchedEliminationPolicyView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getOwnerId(), 120),
                item.getEntityCode(),
                item.getCountry(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedEliminationPolicyView> toBatchedEliminationPolicyViews(List<BatchedEliminationPolicy> items) {
        List<BatchedEliminationPolicyView> views = new ArrayList<>();
        for (BatchedEliminationPolicy item : items) {
            views.add(toBatchedEliminationPolicyView(item));
        }
        return views;
    }

    public static double sumBatchedEliminationPolicyView(BatchedEliminationPolicyView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedLimit + parsedScore;
    }
}
