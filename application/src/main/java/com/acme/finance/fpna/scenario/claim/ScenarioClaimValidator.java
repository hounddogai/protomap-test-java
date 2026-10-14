package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario claim. */
public record ScenarioClaimValidator(List<ScenarioClaimRule> rules) {
    public List<String> validate(ScenarioClaim item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
