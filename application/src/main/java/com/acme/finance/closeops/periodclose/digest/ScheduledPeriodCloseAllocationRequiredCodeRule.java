package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPeriodCloseAllocationRequiredCodeRule(
        String message) implements ScheduledPeriodCloseAllocationRule {
    @Override
    public List<String> check(ScheduledPeriodCloseAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
