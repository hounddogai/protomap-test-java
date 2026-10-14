package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line metric. */
public record CreditLineMetricValidator(List<CreditLineMetricRule> rules) {
    public List<String> validate(CreditLineMetric item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
