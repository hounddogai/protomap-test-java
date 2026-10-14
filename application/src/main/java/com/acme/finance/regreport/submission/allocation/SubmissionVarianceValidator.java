package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission variance. */
public record SubmissionVarianceValidator(List<SubmissionVarianceRule> rules) {
    public List<String> validate(SubmissionVariance item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
