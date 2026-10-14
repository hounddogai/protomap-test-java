package com.acme.finance.fpna.scenario.mapping;

public record CapScenarioWindowAdjuster(double cap) implements ScenarioWindowModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioWindow item, double value) {
        return Math.min(value, cap);
    }
}
