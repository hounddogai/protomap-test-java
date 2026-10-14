package com.acme.finance.fpna.scenario.mapping;

public record PercentScenarioWindowAdjuster(double percent) implements ScenarioWindowModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
