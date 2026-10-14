package com.acme.finance.spendctl.spendlimit.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a spend limit preference. */
public record SpendLimitPreferenceValidator(List<SpendLimitPreferenceRule> rules) {
    public List<String> validate(SpendLimitPreference item) {
        List<String> problems = new ArrayList<>();
        for (SpendLimitPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SpendLimitPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SpendLimitPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SpendLimitPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
