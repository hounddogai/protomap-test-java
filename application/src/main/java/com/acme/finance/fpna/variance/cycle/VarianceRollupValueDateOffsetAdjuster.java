package com.acme.finance.fpna.variance.cycle;

public record VarianceRollupValueDateOffsetAdjuster(double weight) implements VarianceRollupStep {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(VarianceRollup item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
