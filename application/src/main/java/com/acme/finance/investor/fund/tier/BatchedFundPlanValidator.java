package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched fund plan. */
public record BatchedFundPlanValidator(List<BatchedFundPlanRule> rules) {
    public List<String> validate(BatchedFundPlan item) {
        List<String> problems = new ArrayList<>();
        for (BatchedFundPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedFundPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedFundPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedFundPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
