package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario group. */
public record ScenarioGroupValidator(List<ScenarioGroupRule> rules) {
    public List<String> validate(ScenarioGroup item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
