package com.acme.finance.credit.covenant.tier;

public record MinimumWeightedCovenantTierAdjuster(double minimum) implements WeightedCovenantTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedCovenantTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
