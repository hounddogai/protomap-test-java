package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPolicyBreachOverrideViews {
    private BatchedPolicyBreachOverrideViews() {}

    public static BatchedPolicyBreachOverrideView toBatchedPolicyBreachOverrideView(BatchedPolicyBreachOverride item) {
        return new BatchedPolicyBreachOverrideView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isPinned()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPolicyBreachOverrideView> toBatchedPolicyBreachOverrideViews(List<BatchedPolicyBreachOverride> items) {
        List<BatchedPolicyBreachOverrideView> views = new ArrayList<>();
        for (BatchedPolicyBreachOverride item : items) {
            views.add(toBatchedPolicyBreachOverrideView(item));
        }
        return views;
    }

    public static double sumBatchedPolicyBreachOverrideView(BatchedPolicyBreachOverrideView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedPrincipal + parsedMaximum + parsedDiscount;
    }
}
