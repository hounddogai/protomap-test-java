package com.acme.finance.fpna.scenario.template;

public record CapScenarioRequestAdjuster(double cap) implements ScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioRequest item, double value) {
        return Math.min(value, cap);
    }
}
