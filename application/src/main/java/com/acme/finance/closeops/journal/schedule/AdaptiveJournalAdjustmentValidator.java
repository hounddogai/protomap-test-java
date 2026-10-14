package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive journal adjustment. */
public record AdaptiveJournalAdjustmentValidator(List<AdaptiveJournalAdjustmentRule> rules) {
    public List<String> validate(AdaptiveJournalAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveJournalAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveJournalAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveJournalAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveJournalAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
