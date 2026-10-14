package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity tier. */
public record LiquidityTierValidator(List<LiquidityTierRule> rules) {
    public List<String> validate(LiquidityTier item) {
        List<String> problems = new ArrayList<>();
        for (LiquidityTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquidityTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquidityTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquidityTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
