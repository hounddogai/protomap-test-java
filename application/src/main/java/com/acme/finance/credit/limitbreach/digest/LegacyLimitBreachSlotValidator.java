package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy limit breach slot. */
public record LegacyLimitBreachSlotValidator(List<LegacyLimitBreachSlotRule> rules) {
    public List<String> validate(LegacyLimitBreachSlot item) {
        List<String> problems = new ArrayList<>();
        for (LegacyLimitBreachSlotRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(LegacyLimitBreachSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyLimitBreachSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyLimitBreachSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
