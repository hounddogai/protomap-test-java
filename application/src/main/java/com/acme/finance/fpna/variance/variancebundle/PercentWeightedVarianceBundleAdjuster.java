package com.acme.finance.fpna.variance.variancebundle;

public record PercentWeightedVarianceBundleAdjuster(double percent) implements WeightedVarianceBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedVarianceBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
