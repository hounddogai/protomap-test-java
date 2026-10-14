package com.acme.finance.fpna.driver.tier;

public record MinimumWeightedDriverTierAdjuster(double minimum) implements WeightedDriverTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedDriverTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
