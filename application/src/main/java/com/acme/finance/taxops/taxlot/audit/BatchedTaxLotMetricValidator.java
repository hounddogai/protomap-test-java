package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched tax lot metric. */
public record BatchedTaxLotMetricValidator(List<BatchedTaxLotMetricRule> rules) {
    public List<String> validate(BatchedTaxLotMetric item) {
        List<String> problems = new ArrayList<>();
        for (BatchedTaxLotMetricRule rule : rules) {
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

    public void requireValid(BatchedTaxLotMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedTaxLotMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedTaxLotMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
