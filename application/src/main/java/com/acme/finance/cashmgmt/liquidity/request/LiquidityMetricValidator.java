package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity metric. */
public record LiquidityMetricValidator(List<LiquidityMetricRule> rules) {
    public List<String> validate(LiquidityMetric item) {
        List<String> problems = new ArrayList<>();
        for (LiquidityMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquidityMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquidityMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquidityMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
