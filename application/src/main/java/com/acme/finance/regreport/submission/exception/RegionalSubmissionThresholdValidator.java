package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional submission threshold. */
public record RegionalSubmissionThresholdValidator(List<RegionalSubmissionThresholdRule> rules) {
    public List<String> validate(RegionalSubmissionThreshold item) {
        List<String> problems = new ArrayList<>();
        for (RegionalSubmissionThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalSubmissionThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalSubmissionThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalSubmissionThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
