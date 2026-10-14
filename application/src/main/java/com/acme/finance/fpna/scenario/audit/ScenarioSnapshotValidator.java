package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario snapshot. */
public record ScenarioSnapshotValidator(List<ScenarioSnapshotRule> rules) {
    public List<String> validate(ScenarioSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
