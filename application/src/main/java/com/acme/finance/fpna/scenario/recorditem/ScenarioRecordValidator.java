package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario record. */
public record ScenarioRecordValidator(List<ScenarioRecordRule> rules) {
    public List<String> validate(ScenarioRecord item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
