package com.acme.finance.investor.nav.batch;

public record PercentNavBatchAdjuster(double percent) implements NavBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
