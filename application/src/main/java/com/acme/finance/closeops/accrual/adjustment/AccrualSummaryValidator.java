package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual summary. */
public record AccrualSummaryValidator(List<AccrualSummaryRule> rules) {
    public List<String> validate(AccrualSummary item) {
        List<String> problems = new ArrayList<>();
        for (AccrualSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
