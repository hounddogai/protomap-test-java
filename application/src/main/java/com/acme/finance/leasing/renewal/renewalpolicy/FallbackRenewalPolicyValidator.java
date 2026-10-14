package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback renewal policy. */
public record FallbackRenewalPolicyValidator(List<FallbackRenewalPolicyRule> rules) {
    public List<String> validate(FallbackRenewalPolicy item) {
        List<String> problems = new ArrayList<>();
        for (FallbackRenewalPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackRenewalPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackRenewalPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackRenewalPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
