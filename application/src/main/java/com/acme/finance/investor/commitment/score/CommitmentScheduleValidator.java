package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment schedule. */
public record CommitmentScheduleValidator(List<CommitmentScheduleRule> rules) {
    public List<String> validate(CommitmentSchedule item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
