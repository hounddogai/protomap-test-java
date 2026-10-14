package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseAllocationCategoryLengthRule(
        int maxLength) implements SeasonalPeriodCloseAllocationRule {
    @Override
    public List<String> check(SeasonalPeriodCloseAllocation item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
