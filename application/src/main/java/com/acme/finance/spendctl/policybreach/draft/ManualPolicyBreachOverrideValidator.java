package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual policy breach override. */
public record ManualPolicyBreachOverrideValidator(List<ManualPolicyBreachOverrideRule> rules) {
    public List<String> validate(ManualPolicyBreachOverride item) {
        List<String> problems = new ArrayList<>();
        for (ManualPolicyBreachOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualPolicyBreachOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualPolicyBreachOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualPolicyBreachOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
