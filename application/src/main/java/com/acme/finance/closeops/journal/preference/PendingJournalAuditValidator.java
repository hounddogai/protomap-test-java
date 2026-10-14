package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending journal audit. */
public record PendingJournalAuditValidator(List<PendingJournalAuditRule> rules) {
    public List<String> validate(PendingJournalAudit item) {
        List<String> problems = new ArrayList<>();
        for (PendingJournalAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingJournalAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingJournalAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingJournalAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
