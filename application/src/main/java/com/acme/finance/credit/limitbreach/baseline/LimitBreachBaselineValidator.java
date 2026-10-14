package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach baseline. */
public record LimitBreachBaselineValidator(List<LimitBreachBaselineRule> rules) {
    public List<String> validate(LimitBreachBaseline item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
