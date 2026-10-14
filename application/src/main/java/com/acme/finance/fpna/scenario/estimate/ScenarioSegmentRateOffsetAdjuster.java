package com.acme.finance.fpna.scenario.estimate;

public record ScenarioSegmentRateOffsetAdjuster(double weight) implements ScenarioSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ScenarioSegment item, double value) {
        return value + item.getRate() * weight;
    }
}
