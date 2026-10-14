package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public record VarianceAdjustmentUpdatedAtRangeRule(int min, int max) implements VarianceAdjustmentRule {
    @Override
    public List<String> check(VarianceAdjustment item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
