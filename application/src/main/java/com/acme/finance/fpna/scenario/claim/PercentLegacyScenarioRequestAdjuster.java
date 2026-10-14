package com.acme.finance.fpna.scenario.claim;

public record PercentLegacyScenarioRequestAdjuster(double percent) implements LegacyScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyScenarioRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
