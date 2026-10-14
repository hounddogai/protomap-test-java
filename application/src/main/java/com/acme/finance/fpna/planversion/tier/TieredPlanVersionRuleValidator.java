package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered plan version rule. */
public record TieredPlanVersionRuleValidator(List<TieredPlanVersionRuleRule> rules) {
    public List<String> validate(TieredPlanVersionRule item) {
        List<String> problems = new ArrayList<>();
        for (TieredPlanVersionRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredPlanVersionRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredPlanVersionRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredPlanVersionRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
