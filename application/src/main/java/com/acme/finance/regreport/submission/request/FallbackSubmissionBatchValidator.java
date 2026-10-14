package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback submission batch. */
public record FallbackSubmissionBatchValidator(List<FallbackSubmissionBatchRule> rules) {
    public List<String> validate(FallbackSubmissionBatch item) {
        List<String> problems = new ArrayList<>();
        for (FallbackSubmissionBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackSubmissionBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackSubmissionBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackSubmissionBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
