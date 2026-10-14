package com.acme.finance.fpna.scenario.scenarioaudit;

public record PercentRegionalScenarioAuditAdjuster(double percent) implements RegionalScenarioAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalScenarioAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
