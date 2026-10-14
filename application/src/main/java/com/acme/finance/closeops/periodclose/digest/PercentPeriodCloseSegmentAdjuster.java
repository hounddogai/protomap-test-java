package com.acme.finance.closeops.periodclose.digest;

public record PercentPeriodCloseSegmentAdjuster(double percent) implements PeriodCloseSegmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
