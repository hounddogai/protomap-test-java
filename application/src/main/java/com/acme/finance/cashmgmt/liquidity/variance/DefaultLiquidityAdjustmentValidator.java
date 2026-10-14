package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default liquidity adjustment. */
public record DefaultLiquidityAdjustmentValidator(List<DefaultLiquidityAdjustmentRule> rules) {
    public List<String> validate(DefaultLiquidityAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (DefaultLiquidityAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultLiquidityAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultLiquidityAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultLiquidityAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
