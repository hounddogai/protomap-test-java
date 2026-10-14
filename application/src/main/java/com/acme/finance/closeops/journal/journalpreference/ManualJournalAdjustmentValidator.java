package com.acme.finance.closeops.journal.journalpreference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual journal adjustment. */
public record ManualJournalAdjustmentValidator(List<ManualJournalAdjustmentRule> rules) {
    public List<String> validate(ManualJournalAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (ManualJournalAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualJournalAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualJournalAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualJournalAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
