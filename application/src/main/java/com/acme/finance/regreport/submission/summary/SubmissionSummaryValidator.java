package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission summary. */
public record SubmissionSummaryValidator(List<SubmissionSummaryRule> rules) {
    public List<String> validate(SubmissionSummary item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
