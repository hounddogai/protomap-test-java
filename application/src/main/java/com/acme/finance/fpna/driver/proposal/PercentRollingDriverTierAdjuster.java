package com.acme.finance.fpna.driver.proposal;

public record PercentRollingDriverTierAdjuster(double percent) implements RollingDriverTierStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingDriverTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
