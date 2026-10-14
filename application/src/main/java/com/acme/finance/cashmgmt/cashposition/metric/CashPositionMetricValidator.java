package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position metric. */
public record CashPositionMetricValidator(List<CashPositionMetricRule> rules) {
    public List<String> validate(CashPositionMetric item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
