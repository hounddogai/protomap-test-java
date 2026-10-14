package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAdjustmentQuantityRangeRule(int min, int max) implements ConsolidationAdjustmentRule {
    @Override
    public List<String> check(ConsolidationAdjustment item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
