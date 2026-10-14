package com.acme.finance.fpna.scenario.audit;

public record CapScenarioSnapshotAdjuster(double cap) implements ScenarioSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
