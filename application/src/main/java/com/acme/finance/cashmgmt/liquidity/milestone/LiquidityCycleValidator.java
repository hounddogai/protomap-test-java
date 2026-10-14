package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity cycle. */
public record LiquidityCycleValidator(List<LiquidityCycleRule> rules) {
    public List<String> validate(LiquidityCycle item) {
        List<String> problems = new ArrayList<>();
        for (LiquidityCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquidityCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquidityCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquidityCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
