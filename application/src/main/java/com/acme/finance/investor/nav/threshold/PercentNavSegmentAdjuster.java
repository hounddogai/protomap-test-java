package com.acme.finance.investor.nav.threshold;

public record PercentNavSegmentAdjuster(double percent) implements NavSegmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
