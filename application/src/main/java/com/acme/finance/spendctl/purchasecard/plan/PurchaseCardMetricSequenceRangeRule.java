package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardMetricSequenceRangeRule(int min, int max) implements PurchaseCardMetricRule {
    @Override
    public List<String> check(PurchaseCardMetric item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
