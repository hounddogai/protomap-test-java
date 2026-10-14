package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a journal schedule. */
public record JournalScheduleValidator(List<JournalScheduleRule> rules) {
    public List<String> validate(JournalSchedule item) {
        List<String> problems = new ArrayList<>();
        for (JournalScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(JournalSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<JournalSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (JournalSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
