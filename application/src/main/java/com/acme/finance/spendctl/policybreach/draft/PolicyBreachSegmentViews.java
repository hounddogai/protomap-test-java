package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachSegmentViews {
    private PolicyBreachSegmentViews() {}

    public static PolicyBreachSegmentView toPolicyBreachSegmentView(PolicyBreachSegment item) {
        return new PolicyBreachSegmentView(
                item.getCode(),
                item.getLabel(),
                item.getExternalRef(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachSegmentView> toPolicyBreachSegmentViews(List<PolicyBreachSegment> items) {
        List<PolicyBreachSegmentView> views = new ArrayList<>();
        for (PolicyBreachSegment item : items) {
            views.add(toPolicyBreachSegmentView(item));
        }
        return views;
    }

    public static double sumPolicyBreachSegmentView(PolicyBreachSegmentView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedBatchSize + (double) parsedUpdatedAt;
    }
}
