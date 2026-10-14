package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission threshold. */
public record SubmissionThresholdValidator(List<SubmissionThresholdRule> rules) {
    public List<String> validate(SubmissionThreshold item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
