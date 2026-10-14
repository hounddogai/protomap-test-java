package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationAllocationRateRangeRule(
        double min,
        double max) implements PendingConsolidationAllocationRule {
    @Override
    public List<String> check(PendingConsolidationAllocation item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
