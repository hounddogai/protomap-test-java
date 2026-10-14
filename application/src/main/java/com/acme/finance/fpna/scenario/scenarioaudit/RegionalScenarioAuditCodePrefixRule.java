package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalScenarioAuditCodePrefixRule(String prefix) implements RegionalScenarioAuditRule {
    @Override
    public List<String> check(RegionalScenarioAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
