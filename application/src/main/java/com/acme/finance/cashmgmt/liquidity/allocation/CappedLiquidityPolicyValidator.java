package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped liquidity policy. */
public record CappedLiquidityPolicyValidator(List<CappedLiquidityPolicyRule> rules) {
    public List<String> validate(CappedLiquidityPolicy item) {
        List<String> problems = new ArrayList<>();
        for (CappedLiquidityPolicyRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(CappedLiquidityPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedLiquidityPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedLiquidityPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
