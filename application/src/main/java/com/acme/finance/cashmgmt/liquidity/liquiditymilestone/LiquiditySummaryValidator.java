package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity summary. */
public record LiquiditySummaryValidator(List<LiquiditySummaryRule> rules) {
    public List<String> validate(LiquiditySummary item) {
        List<String> problems = new ArrayList<>();
        for (LiquiditySummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquiditySummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquiditySummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquiditySummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
