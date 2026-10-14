package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a journal audit. */
public record JournalAuditValidator(List<JournalAuditRule> rules) {
    public List<String> validate(JournalAudit item) {
        List<String> problems = new ArrayList<>();
        for (JournalAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(JournalAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<JournalAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (JournalAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
