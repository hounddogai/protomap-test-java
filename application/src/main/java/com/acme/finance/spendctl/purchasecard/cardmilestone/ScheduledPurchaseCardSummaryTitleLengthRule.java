package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardSummaryTitleLengthRule(int maxLength) implements ScheduledPurchaseCardSummaryRule {
    @Override
    public List<String> check(ScheduledPurchaseCardSummary item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
