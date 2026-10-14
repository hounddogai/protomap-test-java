package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered plan version override. */
public record TieredPlanVersionOverrideValidator(List<TieredPlanVersionOverrideRule> rules) {
    public List<String> validate(TieredPlanVersionOverride item) {
        List<String> problems = new ArrayList<>();
        for (TieredPlanVersionOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredPlanVersionOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredPlanVersionOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredPlanVersionOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
