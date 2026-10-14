package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario estimate. */
public record ScenarioEstimateValidator(List<ScenarioEstimateRule> rules) {
    public List<String> validate(ScenarioEstimate item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
