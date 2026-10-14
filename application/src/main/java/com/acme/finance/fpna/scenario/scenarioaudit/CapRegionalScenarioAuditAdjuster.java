package com.acme.finance.fpna.scenario.scenarioaudit;

public record CapRegionalScenarioAuditAdjuster(double cap) implements RegionalScenarioAuditAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalScenarioAudit item, double value) {
        return Math.min(value, cap);
    }
}
