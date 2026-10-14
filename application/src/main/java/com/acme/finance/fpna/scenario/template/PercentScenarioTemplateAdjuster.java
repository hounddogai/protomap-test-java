package com.acme.finance.fpna.scenario.template;

public record PercentScenarioTemplateAdjuster(double percent) implements ScenarioTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScenarioTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
