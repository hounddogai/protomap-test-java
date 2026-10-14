package com.acme.finance.fpna.scenario.slot;

public record CapScenarioCycleAdjuster(double cap) implements ScenarioCycleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioCycle item, double value) {
        return Math.min(value, cap);
    }
}
