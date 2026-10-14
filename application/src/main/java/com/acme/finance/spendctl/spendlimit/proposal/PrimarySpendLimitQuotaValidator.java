package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary spend limit quota. */
public record PrimarySpendLimitQuotaValidator(List<PrimarySpendLimitQuotaRule> rules) {
    public List<String> validate(PrimarySpendLimitQuota item) {
        List<String> problems = new ArrayList<>();
        for (PrimarySpendLimitQuotaRule rule : rules) {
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

    public void requireValid(PrimarySpendLimitQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimarySpendLimitQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimarySpendLimitQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
