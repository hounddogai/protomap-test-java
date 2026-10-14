package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedReconciliationPlanViews {
    private BatchedReconciliationPlanViews() {}

    public static BatchedReconciliationPlanView toBatchedReconciliationPlanView(BatchedReconciliationPlan item) {
        return new BatchedReconciliationPlanView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getCreatedAt()),
                item.getSource(),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedReconciliationPlanView> toBatchedReconciliationPlanViews(List<BatchedReconciliationPlan> items) {
        List<BatchedReconciliationPlanView> views = new ArrayList<>();
        for (BatchedReconciliationPlan item : items) {
            views.add(toBatchedReconciliationPlanView(item));
        }
        return views;
    }

    public static double sumBatchedReconciliationPlanView(BatchedReconciliationPlanView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedCreatedAt;
    }
}
