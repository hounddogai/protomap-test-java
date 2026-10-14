package com.acme.finance.closeops.journal.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling journal threshold. */
public record RollingJournalThresholdValidator(List<RollingJournalThresholdRule> rules) {
    public List<String> validate(RollingJournalThreshold item) {
        List<String> problems = new ArrayList<>();
        for (RollingJournalThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingJournalThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingJournalThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingJournalThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
