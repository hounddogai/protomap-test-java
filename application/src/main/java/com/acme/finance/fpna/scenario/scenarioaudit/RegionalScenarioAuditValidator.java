package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional scenario audit. */
public record RegionalScenarioAuditValidator(List<RegionalScenarioAuditRule> rules) {
    public List<String> validate(RegionalScenarioAudit item) {
        List<String> problems = new ArrayList<>();
        for (RegionalScenarioAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalScenarioAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalScenarioAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalScenarioAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
