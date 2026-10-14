package com.acme.finance.fpna.variance.variancebundle;

public record WeightedVarianceBundleDurationMinutesOffsetAdjuster(
        double weight) implements WeightedVarianceBundleModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(WeightedVarianceBundle item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
