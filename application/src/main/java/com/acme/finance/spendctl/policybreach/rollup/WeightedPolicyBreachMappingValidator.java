package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted policy breach mapping. */
public record WeightedPolicyBreachMappingValidator(List<WeightedPolicyBreachMappingRule> rules) {
    public List<String> validate(WeightedPolicyBreachMapping item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPolicyBreachMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedPolicyBreachMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPolicyBreachMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPolicyBreachMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
