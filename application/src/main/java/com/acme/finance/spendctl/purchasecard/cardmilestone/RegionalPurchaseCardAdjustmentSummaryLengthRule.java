package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalPurchaseCardAdjustmentSummaryLengthRule(
        int maxLength) implements RegionalPurchaseCardAdjustmentRule {
    @Override
    public List<String> check(RegionalPurchaseCardAdjustment item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
