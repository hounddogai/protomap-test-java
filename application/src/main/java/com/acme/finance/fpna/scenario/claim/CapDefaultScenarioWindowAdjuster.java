package com.acme.finance.fpna.scenario.claim;

public record CapDefaultScenarioWindowAdjuster(double cap) implements DefaultScenarioWindowAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultScenarioWindow item, double value) {
        return Math.min(value, cap);
    }
}
