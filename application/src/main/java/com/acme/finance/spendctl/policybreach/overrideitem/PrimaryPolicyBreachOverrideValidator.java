package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary policy breach override. */
public record PrimaryPolicyBreachOverrideValidator(List<PrimaryPolicyBreachOverrideRule> rules) {
    public List<String> validate(PrimaryPolicyBreachOverride item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryPolicyBreachOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryPolicyBreachOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryPolicyBreachOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryPolicyBreachOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
