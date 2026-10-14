package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scenario adjustment. */
public record ScenarioAdjustmentValidator(List<ScenarioAdjustmentRule> rules) {
    public List<String> validate(ScenarioAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (ScenarioAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScenarioAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScenarioAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScenarioAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
