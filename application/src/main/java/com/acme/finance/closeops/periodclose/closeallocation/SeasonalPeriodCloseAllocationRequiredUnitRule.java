package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseAllocationRequiredUnitRule(
        String message) implements SeasonalPeriodCloseAllocationRule {
    @Override
    public List<String> check(SeasonalPeriodCloseAllocation item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
