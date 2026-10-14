package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched journal draft. */
public record BatchedJournalDraftValidator(List<BatchedJournalDraftRule> rules) {
    public List<String> validate(BatchedJournalDraft item) {
        List<String> problems = new ArrayList<>();
        for (BatchedJournalDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedJournalDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedJournalDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedJournalDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
