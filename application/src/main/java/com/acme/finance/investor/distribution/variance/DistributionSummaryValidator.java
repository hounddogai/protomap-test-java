package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution summary. */
public record DistributionSummaryValidator(List<DistributionSummaryRule> rules) {
    public List<String> validate(DistributionSummary item) {
        List<String> problems = new ArrayList<>();
        for (DistributionSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
