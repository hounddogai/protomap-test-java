package com.acme.finance.investor.distribution.adjustment;

public record CapDistributionRecordAdjuster(double cap) implements DistributionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionRecord item, double value) {
        return Math.min(value, cap);
    }
}
