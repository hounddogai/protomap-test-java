package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict driver plan. */
public record StrictDriverPlanValidator(List<StrictDriverPlanRule> rules) {
    public List<String> validate(StrictDriverPlan item) {
        List<String> problems = new ArrayList<>();
        for (StrictDriverPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictDriverPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictDriverPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictDriverPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
