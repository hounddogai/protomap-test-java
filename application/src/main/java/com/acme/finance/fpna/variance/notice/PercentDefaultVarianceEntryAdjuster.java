package com.acme.finance.fpna.variance.notice;

public record PercentDefaultVarianceEntryAdjuster(double percent) implements DefaultVarianceEntryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultVarianceEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
