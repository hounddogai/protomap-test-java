package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity rule. */
public record LiquidityRuleValidator(List<LiquidityRuleRule> rules) {
    public List<String> validate(LiquidityRule item) {
        List<String> problems = new ArrayList<>();
        for (LiquidityRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquidityRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquidityRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquidityRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
