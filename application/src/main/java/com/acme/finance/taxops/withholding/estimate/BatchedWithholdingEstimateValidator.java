package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched withholding estimate. */
public record BatchedWithholdingEstimateValidator(List<BatchedWithholdingEstimateRule> rules) {
    public List<String> validate(BatchedWithholdingEstimate item) {
        List<String> problems = new ArrayList<>();
        for (BatchedWithholdingEstimateRule rule : rules) {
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

    public void requireValid(BatchedWithholdingEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedWithholdingEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedWithholdingEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
