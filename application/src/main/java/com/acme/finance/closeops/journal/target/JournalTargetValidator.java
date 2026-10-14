package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a journal target. */
public record JournalTargetValidator(List<JournalTargetRule> rules) {
    public List<String> validate(JournalTarget item) {
        List<String> problems = new ArrayList<>();
        for (JournalTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(JournalTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<JournalTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (JournalTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
