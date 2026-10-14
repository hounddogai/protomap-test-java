package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease entry. */
public record LeaseEntryValidator(List<LeaseEntryRule> rules) {
    public List<String> validate(LeaseEntry item) {
        List<String> problems = new ArrayList<>();
        for (LeaseEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
