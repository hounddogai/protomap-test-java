package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedPeriodCloseAllocationLabelLengthRule(int maxLength) implements WeightedPeriodCloseAllocationRule {
    @Override
    public List<String> check(WeightedPeriodCloseAllocation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
