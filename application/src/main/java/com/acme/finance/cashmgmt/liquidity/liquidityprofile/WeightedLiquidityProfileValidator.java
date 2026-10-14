package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted liquidity profile. */
public record WeightedLiquidityProfileValidator(List<WeightedLiquidityProfileRule> rules) {
    public List<String> validate(WeightedLiquidityProfile item) {
        List<String> problems = new ArrayList<>();
        for (WeightedLiquidityProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedLiquidityProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedLiquidityProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedLiquidityProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
