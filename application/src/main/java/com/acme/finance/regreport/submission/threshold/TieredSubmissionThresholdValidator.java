package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered submission threshold. */
public record TieredSubmissionThresholdValidator(List<TieredSubmissionThresholdRule> rules) {
    public List<String> validate(TieredSubmissionThreshold item) {
        List<String> problems = new ArrayList<>();
        for (TieredSubmissionThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredSubmissionThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredSubmissionThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredSubmissionThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
