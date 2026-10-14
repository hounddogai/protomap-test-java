package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched filing baseline. */
public record BatchedFilingBaselineValidator(List<BatchedFilingBaselineRule> rules) {
    public List<String> validate(BatchedFilingBaseline item) {
        List<String> problems = new ArrayList<>();
        for (BatchedFilingBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedFilingBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedFilingBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedFilingBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
