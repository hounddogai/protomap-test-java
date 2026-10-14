package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional allocation item. */
public record RegionalAllocationItemValidator(List<RegionalAllocationItemRule> rules) {
    public List<String> validate(RegionalAllocationItem item) {
        List<String> problems = new ArrayList<>();
        for (RegionalAllocationItemRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalAllocationItem item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalAllocationItem> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalAllocationItem item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
