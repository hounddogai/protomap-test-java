package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedPeriodCloseAllocationRequiredCodeRule(
        String message) implements WeightedPeriodCloseAllocationRule {
    @Override
    public List<String> check(WeightedPeriodCloseAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
