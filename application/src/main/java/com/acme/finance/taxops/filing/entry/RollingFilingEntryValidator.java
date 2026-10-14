package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling filing entry. */
public record RollingFilingEntryValidator(List<RollingFilingEntryRule> rules) {
    public List<String> validate(RollingFilingEntry item) {
        List<String> problems = new ArrayList<>();
        for (RollingFilingEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingFilingEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingFilingEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingFilingEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
