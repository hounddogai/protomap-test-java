package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAuditRequiredTitleRule(String message) implements ScenarioAuditRule {
    @Override
    public List<String> check(ScenarioAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
