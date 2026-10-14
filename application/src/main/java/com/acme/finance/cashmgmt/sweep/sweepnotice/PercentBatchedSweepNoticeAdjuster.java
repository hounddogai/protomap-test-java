package com.acme.finance.cashmgmt.sweep.sweepnotice;

public record PercentBatchedSweepNoticeAdjuster(double percent) implements BatchedSweepNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedSweepNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
