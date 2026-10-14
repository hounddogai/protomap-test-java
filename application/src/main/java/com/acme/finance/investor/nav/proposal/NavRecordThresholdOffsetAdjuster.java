package com.acme.finance.investor.nav.proposal;

public record NavRecordThresholdOffsetAdjuster(double weight) implements NavRecordAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(NavRecord item, double value) {
        return value + item.getThreshold() * weight;
    }
}
