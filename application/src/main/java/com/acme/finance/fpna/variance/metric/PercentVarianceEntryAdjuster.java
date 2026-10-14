package com.acme.finance.fpna.variance.metric;

public record PercentVarianceEntryAdjuster(double percent) implements VarianceEntryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
