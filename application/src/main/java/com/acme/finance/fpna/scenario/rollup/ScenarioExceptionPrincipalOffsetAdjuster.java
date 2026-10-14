package com.acme.finance.fpna.scenario.rollup;

public record ScenarioExceptionPrincipalOffsetAdjuster(double weight) implements ScenarioExceptionStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(ScenarioException item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
