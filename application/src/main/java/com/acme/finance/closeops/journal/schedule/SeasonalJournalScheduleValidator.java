package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal journal schedule. */
public record SeasonalJournalScheduleValidator(List<SeasonalJournalScheduleRule> rules) {
    public List<String> validate(SeasonalJournalSchedule item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalJournalScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalJournalSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalJournalSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalJournalSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
