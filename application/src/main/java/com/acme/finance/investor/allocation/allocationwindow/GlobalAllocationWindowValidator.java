package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global allocation window. */
public record GlobalAllocationWindowValidator(List<GlobalAllocationWindowRule> rules) {
    public List<String> validate(GlobalAllocationWindow item) {
        List<String> problems = new ArrayList<>();
        for (GlobalAllocationWindowRule rule : rules) {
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

    public void requireValid(GlobalAllocationWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalAllocationWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalAllocationWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
