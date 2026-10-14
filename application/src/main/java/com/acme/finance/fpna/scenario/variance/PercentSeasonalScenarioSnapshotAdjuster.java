package com.acme.finance.fpna.scenario.variance;

public record PercentSeasonalScenarioSnapshotAdjuster(double percent) implements SeasonalScenarioSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalScenarioSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
