package com.acme.finance.fpna.driver.metric;

public record AdaptiveDriverBaselineCapacityOffsetAdjuster(double weight) implements AdaptiveDriverBaselineStep {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(AdaptiveDriverBaseline item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
