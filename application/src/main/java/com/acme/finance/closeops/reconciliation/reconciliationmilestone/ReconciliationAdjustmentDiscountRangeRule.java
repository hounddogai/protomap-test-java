package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAdjustmentDiscountRangeRule(
        double min,
        double max) implements ReconciliationAdjustmentRule {
    @Override
    public List<String> check(ReconciliationAdjustment item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
