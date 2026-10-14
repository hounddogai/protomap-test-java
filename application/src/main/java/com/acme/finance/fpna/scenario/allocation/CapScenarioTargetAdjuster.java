package com.acme.finance.fpna.scenario.allocation;

public record CapScenarioTargetAdjuster(double cap) implements ScenarioTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioTarget item, double value) {
        return Math.min(value, cap);
    }
}
