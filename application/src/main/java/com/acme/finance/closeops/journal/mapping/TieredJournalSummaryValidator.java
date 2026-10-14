package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered journal summary. */
public record TieredJournalSummaryValidator(List<TieredJournalSummaryRule> rules) {
    public List<String> validate(TieredJournalSummary item) {
        List<String> problems = new ArrayList<>();
        for (TieredJournalSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredJournalSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredJournalSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredJournalSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
