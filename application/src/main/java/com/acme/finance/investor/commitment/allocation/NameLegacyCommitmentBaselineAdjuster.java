package com.acme.finance.investor.commitment.allocation;

import java.util.Map;

public record NameLegacyCommitmentBaselineAdjuster(
        Map<String, Double> factors) implements LegacyCommitmentBaselineModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LegacyCommitmentBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
