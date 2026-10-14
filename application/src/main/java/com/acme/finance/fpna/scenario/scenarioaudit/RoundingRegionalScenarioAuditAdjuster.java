package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalScenarioAuditAdjuster(double step) implements RegionalScenarioAuditAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalScenarioAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
