package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered period close audit. */
public record TieredPeriodCloseAuditValidator(List<TieredPeriodCloseAuditRule> rules) {
    public List<String> validate(TieredPeriodCloseAudit item) {
        List<String> problems = new ArrayList<>();
        for (TieredPeriodCloseAuditRule rule : rules) {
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

    public void requireValid(TieredPeriodCloseAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredPeriodCloseAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredPeriodCloseAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
