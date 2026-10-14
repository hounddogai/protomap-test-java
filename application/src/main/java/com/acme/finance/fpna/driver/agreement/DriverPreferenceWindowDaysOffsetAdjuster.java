package com.acme.finance.fpna.driver.agreement;

public record DriverPreferenceWindowDaysOffsetAdjuster(double weight) implements DriverPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(DriverPreference item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
