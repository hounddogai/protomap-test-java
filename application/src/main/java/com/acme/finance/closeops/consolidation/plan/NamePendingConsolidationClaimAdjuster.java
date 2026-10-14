package com.acme.finance.closeops.consolidation.plan;

import java.util.Map;

public record NamePendingConsolidationClaimAdjuster(
        Map<String, Double> factors) implements PendingConsolidationClaimFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingConsolidationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
