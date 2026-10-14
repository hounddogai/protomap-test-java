package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario digest. */
public record ScenarioDigestValidator(List<ScenarioDigestRule> rules) {
    public List<String> validate(ScenarioDigest item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
