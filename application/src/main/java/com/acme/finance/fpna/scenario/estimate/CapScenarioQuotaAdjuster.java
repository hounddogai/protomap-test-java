package com.acme.finance.fpna.scenario.estimate;

public record CapScenarioQuotaAdjuster(double cap) implements ScenarioQuotaModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScenarioQuota item, double value) {
        return Math.min(value, cap);
    }
}
