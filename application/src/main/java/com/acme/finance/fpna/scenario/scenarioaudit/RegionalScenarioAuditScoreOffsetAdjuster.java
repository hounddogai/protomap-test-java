package com.acme.finance.fpna.scenario.scenarioaudit;

public record RegionalScenarioAuditScoreOffsetAdjuster(double weight) implements RegionalScenarioAuditAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(RegionalScenarioAudit item, double value) {
        return value + item.getScore() * weight;
    }
}
