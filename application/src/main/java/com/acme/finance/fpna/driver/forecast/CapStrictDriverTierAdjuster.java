package com.acme.finance.fpna.driver.forecast;

public record CapStrictDriverTierAdjuster(double cap) implements StrictDriverTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictDriverTier item, double value) {
        return Math.min(value, cap);
    }
}
