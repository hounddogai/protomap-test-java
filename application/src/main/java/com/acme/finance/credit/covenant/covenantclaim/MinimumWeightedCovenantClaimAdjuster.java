package com.acme.finance.credit.covenant.covenantclaim;

public record MinimumWeightedCovenantClaimAdjuster(double minimum) implements WeightedCovenantClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedCovenantClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
