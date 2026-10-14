package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict renewal policy. */
public record StrictRenewalPolicyValidator(List<StrictRenewalPolicyRule> rules) {
    public List<String> validate(StrictRenewalPolicy item) {
        List<String> problems = new ArrayList<>();
        for (StrictRenewalPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictRenewalPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictRenewalPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictRenewalPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
