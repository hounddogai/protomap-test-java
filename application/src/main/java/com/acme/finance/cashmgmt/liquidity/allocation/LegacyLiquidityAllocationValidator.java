package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy liquidity allocation. */
public record LegacyLiquidityAllocationValidator(List<LegacyLiquidityAllocationRule> rules) {
    public List<String> validate(LegacyLiquidityAllocation item) {
        List<String> problems = new ArrayList<>();
        for (LegacyLiquidityAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyLiquidityAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyLiquidityAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyLiquidityAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
