package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationAllocationCreatedAtRangeRule(
        int min,
        int max) implements PendingConsolidationAllocationRule {
    @Override
    public List<String> check(PendingConsolidationAllocation item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
