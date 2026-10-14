package com.acme.finance.fpna.driver.agreement;

public record PercentDriverPreferenceAdjuster(double percent) implements DriverPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
