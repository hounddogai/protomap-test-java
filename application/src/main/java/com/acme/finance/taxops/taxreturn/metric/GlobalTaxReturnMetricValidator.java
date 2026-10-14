package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global tax return metric. */
public record GlobalTaxReturnMetricValidator(List<GlobalTaxReturnMetricRule> rules) {
    public List<String> validate(GlobalTaxReturnMetric item) {
        List<String> problems = new ArrayList<>();
        for (GlobalTaxReturnMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalTaxReturnMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalTaxReturnMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalTaxReturnMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
