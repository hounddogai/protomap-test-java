package com.acme.finance.fpna.driver.forecast;

public record PercentStrictDriverTierAdjuster(double percent) implements StrictDriverTierFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictDriverTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
