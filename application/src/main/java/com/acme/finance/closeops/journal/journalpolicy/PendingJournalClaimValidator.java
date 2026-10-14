package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending journal claim. */
public record PendingJournalClaimValidator(List<PendingJournalClaimRule> rules) {
    public List<String> validate(PendingJournalClaim item) {
        List<String> problems = new ArrayList<>();
        for (PendingJournalClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingJournalClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingJournalClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingJournalClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
