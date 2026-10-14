package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardSummaryCodeLengthRule(int maxLength) implements ScheduledPurchaseCardSummaryRule {
    @Override
    public List<String> check(ScheduledPurchaseCardSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
