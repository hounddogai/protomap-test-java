package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback pool entry. */
public record FallbackPoolEntryValidator(List<FallbackPoolEntryRule> rules) {
    public List<String> validate(FallbackPoolEntry item) {
        List<String> problems = new ArrayList<>();
        for (FallbackPoolEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackPoolEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackPoolEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackPoolEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
