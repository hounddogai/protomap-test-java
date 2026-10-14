package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted spend limit window. */
public record WeightedSpendLimitWindowValidator(List<WeightedSpendLimitWindowRule> rules) {
    public List<String> validate(WeightedSpendLimitWindow item) {
        List<String> problems = new ArrayList<>();
        for (WeightedSpendLimitWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedSpendLimitWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedSpendLimitWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedSpendLimitWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
