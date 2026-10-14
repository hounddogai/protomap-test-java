package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional journal draft. */
public record RegionalJournalDraftValidator(List<RegionalJournalDraftRule> rules) {
    public List<String> validate(RegionalJournalDraft item) {
        List<String> problems = new ArrayList<>();
        for (RegionalJournalDraftRule rule : rules) {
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

    public void requireValid(RegionalJournalDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalJournalDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalJournalDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
