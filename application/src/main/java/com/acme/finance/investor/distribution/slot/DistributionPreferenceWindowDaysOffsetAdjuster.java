package com.acme.finance.investor.distribution.slot;

public record DistributionPreferenceWindowDaysOffsetAdjuster(double weight) implements DistributionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(DistributionPreference item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
