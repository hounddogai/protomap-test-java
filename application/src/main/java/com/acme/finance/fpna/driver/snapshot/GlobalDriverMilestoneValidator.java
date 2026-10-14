package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global driver milestone. */
public record GlobalDriverMilestoneValidator(List<GlobalDriverMilestoneRule> rules) {
    public List<String> validate(GlobalDriverMilestone item) {
        List<String> problems = new ArrayList<>();
        for (GlobalDriverMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalDriverMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalDriverMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalDriverMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
