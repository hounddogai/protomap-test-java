package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted submission cycle. */
public record WeightedSubmissionCycleValidator(List<WeightedSubmissionCycleRule> rules) {
    public List<String> validate(WeightedSubmissionCycle item) {
        List<String> problems = new ArrayList<>();
        for (WeightedSubmissionCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedSubmissionCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedSubmissionCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedSubmissionCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
