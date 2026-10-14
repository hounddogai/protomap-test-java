package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a journal quota. */
public record JournalQuotaValidator(List<JournalQuotaRule> rules) {
    public List<String> validate(JournalQuota item) {
        List<String> problems = new ArrayList<>();
        for (JournalQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(JournalQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<JournalQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (JournalQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
