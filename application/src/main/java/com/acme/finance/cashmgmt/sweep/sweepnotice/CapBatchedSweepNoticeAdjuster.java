package com.acme.finance.cashmgmt.sweep.sweepnotice;

public record CapBatchedSweepNoticeAdjuster(double cap) implements BatchedSweepNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedSweepNotice item, double value) {
        return Math.min(value, cap);
    }
}
