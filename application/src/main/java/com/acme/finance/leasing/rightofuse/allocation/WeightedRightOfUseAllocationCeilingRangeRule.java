package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedRightOfUseAllocationCeilingRangeRule(
        double min,
        double max) implements WeightedRightOfUseAllocationRule {
    @Override
    public List<String> check(WeightedRightOfUseAllocation item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
