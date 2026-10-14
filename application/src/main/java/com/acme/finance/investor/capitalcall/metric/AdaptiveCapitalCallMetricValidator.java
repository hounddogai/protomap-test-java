package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive capital call metric. */
public record AdaptiveCapitalCallMetricValidator(List<AdaptiveCapitalCallMetricRule> rules) {
    public List<String> validate(AdaptiveCapitalCallMetric item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveCapitalCallMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveCapitalCallMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveCapitalCallMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveCapitalCallMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
