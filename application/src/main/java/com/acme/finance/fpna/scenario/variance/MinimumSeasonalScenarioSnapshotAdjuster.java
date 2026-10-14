package com.acme.finance.fpna.scenario.variance;

public record MinimumSeasonalScenarioSnapshotAdjuster(double minimum) implements SeasonalScenarioSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalScenarioSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
