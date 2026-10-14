package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot metric. */
public record TaxLotMetricValidator(List<TaxLotMetricRule> rules) {
    public List<String> validate(TaxLotMetric item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxLotMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
