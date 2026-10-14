package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity quota. */
public record LiquidityQuotaValidator(List<LiquidityQuotaRule> rules) {
    public List<String> validate(LiquidityQuota item) {
        List<String> problems = new ArrayList<>();
        for (LiquidityQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquidityQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquidityQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquidityQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
