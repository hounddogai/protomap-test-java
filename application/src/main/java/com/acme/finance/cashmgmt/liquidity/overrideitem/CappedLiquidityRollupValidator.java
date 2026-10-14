package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped liquidity rollup. */
public record CappedLiquidityRollupValidator(List<CappedLiquidityRollupRule> rules) {
    public List<String> validate(CappedLiquidityRollup item) {
        List<String> problems = new ArrayList<>();
        for (CappedLiquidityRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedLiquidityRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedLiquidityRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedLiquidityRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
