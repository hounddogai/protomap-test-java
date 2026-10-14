package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a journal adjustment. */
public record JournalAdjustmentValidator(List<JournalAdjustmentRule> rules) {
    public List<String> validate(JournalAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (JournalAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(JournalAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<JournalAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (JournalAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
