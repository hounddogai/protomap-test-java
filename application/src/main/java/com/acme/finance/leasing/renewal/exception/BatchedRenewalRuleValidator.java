package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched renewal rule. */
public record BatchedRenewalRuleValidator(List<BatchedRenewalRuleRule> rules) {
    public List<String> validate(BatchedRenewalRule item) {
        List<String> problems = new ArrayList<>();
        for (BatchedRenewalRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedRenewalRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedRenewalRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedRenewalRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
