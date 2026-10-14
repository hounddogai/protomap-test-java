package com.acme.finance.cashmgmt.sweep.proposal;

public record PercentSweepAdjustmentAdjuster(double percent) implements SweepAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
