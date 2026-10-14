package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardSummaryRequiredTitleRule(
        String message) implements ScheduledPurchaseCardSummaryRule {
    @Override
    public List<String> check(ScheduledPurchaseCardSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
