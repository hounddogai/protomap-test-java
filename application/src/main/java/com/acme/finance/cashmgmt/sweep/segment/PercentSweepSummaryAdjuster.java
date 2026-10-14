package com.acme.finance.cashmgmt.sweep.segment;

public record PercentSweepSummaryAdjuster(double percent) implements SweepSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
