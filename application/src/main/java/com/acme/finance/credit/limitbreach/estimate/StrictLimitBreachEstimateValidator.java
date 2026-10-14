package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict limit breach estimate. */
public record StrictLimitBreachEstimateValidator(List<StrictLimitBreachEstimateRule> rules) {
    public List<String> validate(StrictLimitBreachEstimate item) {
        List<String> problems = new ArrayList<>();
        for (StrictLimitBreachEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictLimitBreachEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictLimitBreachEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictLimitBreachEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
