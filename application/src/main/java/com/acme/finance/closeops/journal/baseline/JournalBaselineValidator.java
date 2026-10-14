package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a journal baseline. */
public record JournalBaselineValidator(List<JournalBaselineRule> rules) {
    public List<String> validate(JournalBaseline item) {
        List<String> problems = new ArrayList<>();
        for (JournalBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(JournalBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<JournalBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (JournalBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
