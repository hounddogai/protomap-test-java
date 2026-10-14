package com.acme.finance.fpna.scenario.estimate;

public record MinimumScenarioSegmentAdjuster(double minimum) implements ScenarioSegmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
