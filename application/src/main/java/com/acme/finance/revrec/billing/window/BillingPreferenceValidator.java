package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a billing preference. */
public record BillingPreferenceValidator(List<BillingPreferenceRule> rules) {
    public List<String> validate(BillingPreference item) {
        List<String> problems = new ArrayList<>();
        for (BillingPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BillingPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BillingPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BillingPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
