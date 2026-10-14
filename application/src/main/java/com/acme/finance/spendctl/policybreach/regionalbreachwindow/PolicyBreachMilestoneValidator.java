package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a policy breach milestone. */
public record PolicyBreachMilestoneValidator(List<PolicyBreachMilestoneRule> rules) {
    public List<String> validate(PolicyBreachMilestone item) {
        List<String> problems = new ArrayList<>();
        for (PolicyBreachMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PolicyBreachMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PolicyBreachMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PolicyBreachMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
