package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record WeightedAllocationEntryPriorityRangeRule(int min, int max) implements WeightedAllocationEntryRule {
    @Override
    public List<String> check(WeightedAllocationEntry item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
