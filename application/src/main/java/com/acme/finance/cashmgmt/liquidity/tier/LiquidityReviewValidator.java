package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity review. */
public record LiquidityReviewValidator(List<LiquidityReviewRule> rules) {
    public List<String> validate(LiquidityReview item) {
        List<String> problems = new ArrayList<>();
        for (LiquidityReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquidityReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquidityReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquidityReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
