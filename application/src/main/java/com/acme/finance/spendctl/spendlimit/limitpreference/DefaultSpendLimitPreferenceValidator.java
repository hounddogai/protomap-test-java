package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default spend limit preference. */
public record DefaultSpendLimitPreferenceValidator(List<DefaultSpendLimitPreferenceRule> rules) {
    public List<String> validate(DefaultSpendLimitPreference item) {
        List<String> problems = new ArrayList<>();
        for (DefaultSpendLimitPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultSpendLimitPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultSpendLimitPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultSpendLimitPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
