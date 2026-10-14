package com.acme.finance.fpna.scenario.estimate;

public record CapScenarioSegmentAdjuster(double cap) implements ScenarioSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioSegment item, double value) {
        return Math.min(value, cap);
    }
}
