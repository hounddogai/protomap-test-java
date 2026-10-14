package com.acme.finance.fpna.scenario.template;

public record PercentScenarioRequestAdjuster(double percent) implements ScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
