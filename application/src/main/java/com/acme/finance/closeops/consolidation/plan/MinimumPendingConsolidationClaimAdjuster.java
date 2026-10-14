package com.acme.finance.closeops.consolidation.plan;

public record MinimumPendingConsolidationClaimAdjuster(double minimum) implements PendingConsolidationClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingConsolidationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
