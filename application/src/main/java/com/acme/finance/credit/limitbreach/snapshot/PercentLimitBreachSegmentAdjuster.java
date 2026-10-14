package com.acme.finance.credit.limitbreach.snapshot;

public record PercentLimitBreachSegmentAdjuster(double percent) implements LimitBreachSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
