package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity segment. */
public record LiquiditySegmentValidator(List<LiquiditySegmentRule> rules) {
    public List<String> validate(LiquiditySegment item) {
        List<String> problems = new ArrayList<>();
        for (LiquiditySegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquiditySegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquiditySegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquiditySegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
