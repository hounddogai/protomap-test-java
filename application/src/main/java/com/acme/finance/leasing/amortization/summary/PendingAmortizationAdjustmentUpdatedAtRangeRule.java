package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public record PendingAmortizationAdjustmentUpdatedAtRangeRule(
        int min,
        int max) implements PendingAmortizationAdjustmentRule {
    @Override
    public List<String> check(PendingAmortizationAdjustment item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
