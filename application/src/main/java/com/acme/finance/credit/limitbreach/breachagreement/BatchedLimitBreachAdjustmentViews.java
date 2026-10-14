package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedLimitBreachAdjustmentViews {
    private BatchedLimitBreachAdjustmentViews() {}

    public static BatchedLimitBreachAdjustmentView toBatchedLimitBreachAdjustmentView(BatchedLimitBreachAdjustment item) {
        return new BatchedLimitBreachAdjustmentView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedLimitBreachAdjustmentView> toBatchedLimitBreachAdjustmentViews(List<BatchedLimitBreachAdjustment> items) {
        List<BatchedLimitBreachAdjustmentView> views = new ArrayList<>();
        for (BatchedLimitBreachAdjustment item : items) {
            views.add(toBatchedLimitBreachAdjustmentView(item));
        }
        return views;
    }

    public static double sumBatchedLimitBreachAdjustmentView(BatchedLimitBreachAdjustmentView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedRevision + (double) parsedStartsAt;
    }
}
