package com.acme.finance.fpna.driver.proposal;

public record MinimumRollingDriverTierAdjuster(double minimum) implements RollingDriverTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingDriverTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
