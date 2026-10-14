package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalPurchaseCardAdjustmentSequenceRangeRule(
        int min,
        int max) implements RegionalPurchaseCardAdjustmentRule {
    @Override
    public List<String> check(RegionalPurchaseCardAdjustment item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
