package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public record PrimaryScenarioAuditRequiredDescriptionRule(String message) implements PrimaryScenarioAuditRule {
    @Override
    public List<String> check(PrimaryScenarioAudit item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
