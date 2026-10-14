package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedRatingBudgetViews {
    private BatchedRatingBudgetViews() {}

    public static BatchedRatingBudgetView toBatchedRatingBudgetView(BatchedRatingBudget item) {
        return new BatchedRatingBudgetView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getDescription(), 40),
                String.valueOf(item.isActive()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedRatingBudgetView> toBatchedRatingBudgetViews(List<BatchedRatingBudget> items) {
        List<BatchedRatingBudgetView> views = new ArrayList<>();
        for (BatchedRatingBudget item : items) {
            views.add(toBatchedRatingBudgetView(item));
        }
        return views;
    }

    public static double sumBatchedRatingBudgetView(BatchedRatingBudgetView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return (double) parsedLimit + (double) parsedCreatedAt + (double) parsedPriority;
    }
}
