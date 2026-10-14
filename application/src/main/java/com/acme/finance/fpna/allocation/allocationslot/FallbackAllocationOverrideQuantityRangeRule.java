package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationOverrideQuantityRangeRule(int min, int max) implements FallbackAllocationOverrideRule {
    @Override
    public List<String> check(FallbackAllocationOverride item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
