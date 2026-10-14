package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling limit breach milestone. */
public record RollingLimitBreachMilestoneValidator(List<RollingLimitBreachMilestoneRule> rules) {
    public List<String> validate(RollingLimitBreachMilestone item) {
        List<String> problems = new ArrayList<>();
        for (RollingLimitBreachMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingLimitBreachMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingLimitBreachMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingLimitBreachMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
