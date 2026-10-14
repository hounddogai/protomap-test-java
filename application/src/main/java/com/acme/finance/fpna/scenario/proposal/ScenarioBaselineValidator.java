package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario baseline. */
public record ScenarioBaselineValidator(List<ScenarioBaselineRule> rules) {
    public List<String> validate(ScenarioBaseline item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
