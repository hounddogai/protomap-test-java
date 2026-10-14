package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled liquidity profile. */
public record ScheduledLiquidityProfileValidator(List<ScheduledLiquidityProfileRule> rules) {
    public List<String> validate(ScheduledLiquidityProfile item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledLiquidityProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledLiquidityProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledLiquidityProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledLiquidityProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
