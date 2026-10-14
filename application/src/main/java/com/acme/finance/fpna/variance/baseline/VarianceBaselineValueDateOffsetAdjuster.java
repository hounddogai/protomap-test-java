package com.acme.finance.fpna.variance.baseline;

public record VarianceBaselineValueDateOffsetAdjuster(double weight) implements VarianceBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(VarianceBaseline item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
