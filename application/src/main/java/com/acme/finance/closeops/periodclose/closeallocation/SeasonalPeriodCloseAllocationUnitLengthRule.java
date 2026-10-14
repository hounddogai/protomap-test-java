package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseAllocationUnitLengthRule(int maxLength) implements SeasonalPeriodCloseAllocationRule {
    @Override
    public List<String> check(SeasonalPeriodCloseAllocation item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
