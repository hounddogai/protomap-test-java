package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a spend limit override. */
public record SpendLimitOverrideValidator(List<SpendLimitOverrideRule> rules) {
    public List<String> validate(SpendLimitOverride item) {
        List<String> problems = new ArrayList<>();
        for (SpendLimitOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SpendLimitOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SpendLimitOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SpendLimitOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
