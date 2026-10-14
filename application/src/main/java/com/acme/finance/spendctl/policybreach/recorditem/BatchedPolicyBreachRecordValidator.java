package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched policy breach record. */
public record BatchedPolicyBreachRecordValidator(List<BatchedPolicyBreachRecordRule> rules) {
    public List<String> validate(BatchedPolicyBreachRecord item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPolicyBreachRecordRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(BatchedPolicyBreachRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPolicyBreachRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPolicyBreachRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
