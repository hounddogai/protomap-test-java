package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled statutory return record. */
public record ScheduledStatutoryReturnRecordValidator(List<ScheduledStatutoryReturnRecordRule> rules) {
    public List<String> validate(ScheduledStatutoryReturnRecord item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledStatutoryReturnRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledStatutoryReturnRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledStatutoryReturnRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledStatutoryReturnRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
