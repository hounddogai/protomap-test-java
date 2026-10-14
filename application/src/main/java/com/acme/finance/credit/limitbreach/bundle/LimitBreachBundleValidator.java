package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach bundle. */
public record LimitBreachBundleValidator(List<LimitBreachBundleRule> rules) {
    public List<String> validate(LimitBreachBundle item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
