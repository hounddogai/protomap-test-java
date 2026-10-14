package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict accrual summary. */
public record StrictAccrualSummaryValidator(List<StrictAccrualSummaryRule> rules) {
    public List<String> validate(StrictAccrualSummary item) {
        List<String> problems = new ArrayList<>();
        for (StrictAccrualSummaryRule rule : rules) {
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

    public void requireValid(StrictAccrualSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictAccrualSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictAccrualSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
