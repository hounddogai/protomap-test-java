package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardSummaryLimitRangeRule(int min, int max) implements ScheduledPurchaseCardSummaryRule {
    @Override
    public List<String> check(ScheduledPurchaseCardSummary item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
