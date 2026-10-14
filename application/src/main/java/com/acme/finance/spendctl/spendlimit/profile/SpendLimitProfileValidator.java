package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a spend limit profile. */
public record SpendLimitProfileValidator(List<SpendLimitProfileRule> rules) {
    public List<String> validate(SpendLimitProfile item) {
        List<String> problems = new ArrayList<>();
        for (SpendLimitProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SpendLimitProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SpendLimitProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SpendLimitProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
