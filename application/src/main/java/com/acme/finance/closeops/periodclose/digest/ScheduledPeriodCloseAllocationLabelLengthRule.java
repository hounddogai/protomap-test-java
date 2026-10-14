package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPeriodCloseAllocationLabelLengthRule(
        int maxLength) implements ScheduledPeriodCloseAllocationRule {
    @Override
    public List<String> check(ScheduledPeriodCloseAllocation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
