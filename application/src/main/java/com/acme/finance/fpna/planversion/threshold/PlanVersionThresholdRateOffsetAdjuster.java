package com.acme.finance.fpna.planversion.threshold;

public record PlanVersionThresholdRateOffsetAdjuster(double weight) implements PlanVersionThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(PlanVersionThreshold item, double value) {
        return value + item.getRate() * weight;
    }
}
