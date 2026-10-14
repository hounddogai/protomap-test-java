package com.acme.finance.closeops.consolidation.segment;

public record MinimumConsolidationClaimAdjuster(double minimum) implements ConsolidationClaimStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
