package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario assignment. */
public record ScenarioAssignmentValidator(List<ScenarioAssignmentRule> rules) {
    public List<String> validate(ScenarioAssignment item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
