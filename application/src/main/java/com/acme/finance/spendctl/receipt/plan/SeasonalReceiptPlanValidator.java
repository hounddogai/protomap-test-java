package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal receipt plan. */
public record SeasonalReceiptPlanValidator(List<SeasonalReceiptPlanRule> rules) {
    public List<String> validate(SeasonalReceiptPlan item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalReceiptPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalReceiptPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalReceiptPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalReceiptPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
