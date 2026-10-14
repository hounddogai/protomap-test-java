package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global period close mapping. */
public record GlobalPeriodCloseMappingValidator(List<GlobalPeriodCloseMappingRule> rules) {
    public List<String> validate(GlobalPeriodCloseMapping item) {
        List<String> problems = new ArrayList<>();
        for (GlobalPeriodCloseMappingRule rule : rules) {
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

    public void requireValid(GlobalPeriodCloseMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalPeriodCloseMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalPeriodCloseMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
