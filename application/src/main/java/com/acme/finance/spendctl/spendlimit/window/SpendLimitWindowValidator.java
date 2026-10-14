package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a spend limit window. */
public record SpendLimitWindowValidator(List<SpendLimitWindowRule> rules) {
    public List<String> validate(SpendLimitWindow item) {
        List<String> problems = new ArrayList<>();
        for (SpendLimitWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SpendLimitWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SpendLimitWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SpendLimitWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
