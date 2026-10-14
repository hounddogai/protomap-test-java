package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback fund preference. */
public record FallbackFundPreferenceValidator(List<FallbackFundPreferenceRule> rules) {
    public List<String> validate(FallbackFundPreference item) {
        List<String> problems = new ArrayList<>();
        for (FallbackFundPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackFundPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackFundPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackFundPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
