package com.acme.finance.investor.distribution.adjustment;

public record PercentDistributionRecordAdjuster(double percent) implements DistributionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
