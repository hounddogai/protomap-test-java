package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling policy breach slot. */
public record RollingPolicyBreachSlotValidator(List<RollingPolicyBreachSlotRule> rules) {
    public List<String> validate(RollingPolicyBreachSlot item) {
        List<String> problems = new ArrayList<>();
        for (RollingPolicyBreachSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingPolicyBreachSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingPolicyBreachSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingPolicyBreachSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
