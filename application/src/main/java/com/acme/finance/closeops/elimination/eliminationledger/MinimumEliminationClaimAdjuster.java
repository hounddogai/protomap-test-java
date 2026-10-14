package com.acme.finance.closeops.elimination.eliminationledger;

public record MinimumEliminationClaimAdjuster(double minimum) implements EliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
