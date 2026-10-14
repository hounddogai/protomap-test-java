package com.acme.finance.fpna.variance.baseline;

public record PercentVarianceBaselineAdjuster(double percent) implements VarianceBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
