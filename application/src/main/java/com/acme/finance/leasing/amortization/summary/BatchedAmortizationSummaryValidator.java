package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched amortization summary. */
public record BatchedAmortizationSummaryValidator(List<BatchedAmortizationSummaryRule> rules) {
    public List<String> validate(BatchedAmortizationSummary item) {
        List<String> problems = new ArrayList<>();
        for (BatchedAmortizationSummaryRule rule : rules) {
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

    public void requireValid(BatchedAmortizationSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedAmortizationSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedAmortizationSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
