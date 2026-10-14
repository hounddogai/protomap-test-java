package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending submission override. */
public record PendingSubmissionOverrideValidator(List<PendingSubmissionOverrideRule> rules) {
    public List<String> validate(PendingSubmissionOverride item) {
        List<String> problems = new ArrayList<>();
        for (PendingSubmissionOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingSubmissionOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingSubmissionOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingSubmissionOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
