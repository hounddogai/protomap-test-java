package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.Map;

public record CountryRegionalScenarioAuditAdjuster(
        Map<String, Double> factors) implements RegionalScenarioAuditAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RegionalScenarioAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
