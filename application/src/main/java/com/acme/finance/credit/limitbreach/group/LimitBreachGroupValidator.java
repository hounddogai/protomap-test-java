package com.acme.finance.credit.limitbreach.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach group. */
public record LimitBreachGroupValidator(List<LimitBreachGroupRule> rules) {
    public List<String> validate(LimitBreachGroup item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
