package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy liquidity threshold. */
public record LegacyLiquidityThresholdValidator(List<LegacyLiquidityThresholdRule> rules) {
    public List<String> validate(LegacyLiquidityThreshold item) {
        List<String> problems = new ArrayList<>();
        for (LegacyLiquidityThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyLiquidityThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyLiquidityThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyLiquidityThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
