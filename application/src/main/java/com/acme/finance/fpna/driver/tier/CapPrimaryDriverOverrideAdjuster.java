package com.acme.finance.fpna.driver.tier;

public record CapPrimaryDriverOverrideAdjuster(double cap) implements PrimaryDriverOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryDriverOverride item, double value) {
        return Math.min(value, cap);
    }
}
