package com.acme.finance.fpna.scenario.variance;

public record ScenarioVarianceExposureOffsetAdjuster(double weight) implements ScenarioVarianceModifier {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(ScenarioVariance item, double value) {
        return value + item.getExposure() * weight;
    }
}
