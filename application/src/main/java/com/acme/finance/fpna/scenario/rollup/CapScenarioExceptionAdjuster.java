package com.acme.finance.fpna.scenario.rollup;

public record CapScenarioExceptionAdjuster(double cap) implements ScenarioExceptionStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioException item, double value) {
        return Math.min(value, cap);
    }
}
