package com.acme.finance.fpna.scenario.recorditem;

public record CapScenarioPlanAdjuster(double cap) implements ScenarioPlanAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioPlan item, double value) {
        return Math.min(value, cap);
    }
}
