package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record LenientConsolidationAllocationUpdatedAtRangeRule(
        int min,
        int max) implements LenientConsolidationAllocationRule {
    @Override
    public List<String> check(LenientConsolidationAllocation item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
