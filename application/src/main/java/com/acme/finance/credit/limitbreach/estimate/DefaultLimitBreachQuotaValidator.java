package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default limit breach quota. */
public record DefaultLimitBreachQuotaValidator(List<DefaultLimitBreachQuotaRule> rules) {
    public List<String> validate(DefaultLimitBreachQuota item) {
        List<String> problems = new ArrayList<>();
        for (DefaultLimitBreachQuotaRule rule : rules) {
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

    public void requireValid(DefaultLimitBreachQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultLimitBreachQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultLimitBreachQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
