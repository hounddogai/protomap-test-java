package com.acme.finance.fpna.scenario.claim;

public record PercentDefaultScenarioWindowAdjuster(double percent) implements DefaultScenarioWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultScenarioWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
