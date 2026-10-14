package com.acme.finance.regreport.submission.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission metric. */
public record SubmissionMetricValidator(List<SubmissionMetricRule> rules) {
    public List<String> validate(SubmissionMetric item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
