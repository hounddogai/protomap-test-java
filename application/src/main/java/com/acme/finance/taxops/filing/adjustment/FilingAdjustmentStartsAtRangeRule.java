package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FilingAdjustmentStartsAtRangeRule(int min, int max) implements FilingAdjustmentRule {
    @Override
    public List<String> check(FilingAdjustment item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
