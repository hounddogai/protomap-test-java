package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted credit line assignment. */
public record WeightedCreditLineAssignmentValidator(List<WeightedCreditLineAssignmentRule> rules) {
    public List<String> validate(WeightedCreditLineAssignment item) {
        List<String> problems = new ArrayList<>();
        for (WeightedCreditLineAssignmentRule rule : rules) {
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

    public void requireValid(WeightedCreditLineAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedCreditLineAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedCreditLineAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
