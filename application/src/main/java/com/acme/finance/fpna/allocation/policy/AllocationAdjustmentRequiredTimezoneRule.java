package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public record AllocationAdjustmentRequiredTimezoneRule(String message) implements AllocationAdjustmentRule {
    @Override
    public List<String> check(AllocationAdjustment item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
