package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationAllocationMaximumRangeRule(
        double min,
        double max) implements ScheduledConsolidationAllocationRule {
    @Override
    public List<String> check(ScheduledConsolidationAllocation item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
