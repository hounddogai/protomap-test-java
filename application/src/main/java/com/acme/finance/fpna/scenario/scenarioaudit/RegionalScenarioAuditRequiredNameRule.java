package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioAuditRequiredNameRule(String message) implements RegionalScenarioAuditRule {
    @Override
    public List<String> check(RegionalScenarioAudit item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
