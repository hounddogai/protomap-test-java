package com.acme.finance.fpna.driver.agreement;

public record CapDriverPreferenceAdjuster(double cap) implements DriverPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverPreference item, double value) {
        return Math.min(value, cap);
    }
}
