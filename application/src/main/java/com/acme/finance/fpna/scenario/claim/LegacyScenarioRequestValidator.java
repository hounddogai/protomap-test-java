package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy scenario request. */
public record LegacyScenarioRequestValidator(List<LegacyScenarioRequestRule> rules) {
    public List<String> validate(LegacyScenarioRequest item) {
        List<String> problems = new ArrayList<>();
        for (LegacyScenarioRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyScenarioRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyScenarioRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyScenarioRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
