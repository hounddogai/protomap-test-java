package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a journal estimate. */
public record JournalEstimateValidator(List<JournalEstimateRule> rules) {
    public List<String> validate(JournalEstimate item) {
        List<String> problems = new ArrayList<>();
        for (JournalEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(JournalEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<JournalEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (JournalEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
