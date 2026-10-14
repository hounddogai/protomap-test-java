package com.acme.finance.fpna.variance.variancebundle;

public record MinimumWeightedVarianceBundleAdjuster(double minimum) implements WeightedVarianceBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedVarianceBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
