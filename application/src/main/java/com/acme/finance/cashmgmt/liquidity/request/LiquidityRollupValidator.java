package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity rollup. */
public record LiquidityRollupValidator(List<LiquidityRollupRule> rules) {
    public List<String> validate(LiquidityRollup item) {
        List<String> problems = new ArrayList<>();
        for (LiquidityRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquidityRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquidityRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquidityRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
