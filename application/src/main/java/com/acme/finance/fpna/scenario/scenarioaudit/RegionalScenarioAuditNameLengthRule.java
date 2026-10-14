package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioAuditNameLengthRule(int maxLength) implements RegionalScenarioAuditRule {
    @Override
    public List<String> check(RegionalScenarioAudit item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
