package com.acme.finance.closeops.elimination.claim;

import java.util.Map;

public record TitleCappedEliminationClaimAdjuster(
        Map<String, Double> factors) implements CappedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CappedEliminationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
