package com.acme.finance.fpna.scenario.estimate;

public record PercentScenarioSegmentAdjuster(double percent) implements ScenarioSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
