package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario mapping. */
public record ScenarioMappingValidator(List<ScenarioMappingRule> rules) {
    public List<String> validate(ScenarioMapping item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
