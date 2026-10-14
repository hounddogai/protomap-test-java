package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted filing estimate. */
public record WeightedFilingEstimateValidator(List<WeightedFilingEstimateRule> rules) {
    public List<String> validate(WeightedFilingEstimate item) {
        List<String> problems = new ArrayList<>();
        for (WeightedFilingEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedFilingEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedFilingEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedFilingEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
