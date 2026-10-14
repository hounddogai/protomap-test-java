package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling scenario bundle. */
public record RollingScenarioBundleValidator(List<RollingScenarioBundleRule> rules) {
    public List<String> validate(RollingScenarioBundle item) {
        List<String> problems = new ArrayList<>();
        for (RollingScenarioBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingScenarioBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingScenarioBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingScenarioBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
