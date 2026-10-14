package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual limit breach group. */
public record ManualLimitBreachGroupValidator(List<ManualLimitBreachGroupRule> rules) {
    public List<String> validate(ManualLimitBreachGroup item) {
        List<String> problems = new ArrayList<>();
        for (ManualLimitBreachGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualLimitBreachGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualLimitBreachGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualLimitBreachGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
