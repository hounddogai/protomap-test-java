package com.acme.finance.fpna.scenario.claim;

public record CapLegacyScenarioRequestAdjuster(double cap) implements LegacyScenarioRequestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyScenarioRequest item, double value) {
        return Math.min(value, cap);
    }
}
