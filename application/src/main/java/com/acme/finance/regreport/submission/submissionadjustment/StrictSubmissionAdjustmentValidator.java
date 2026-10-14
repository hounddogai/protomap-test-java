package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict submission adjustment. */
public record StrictSubmissionAdjustmentValidator(List<StrictSubmissionAdjustmentRule> rules) {
    public List<String> validate(StrictSubmissionAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (StrictSubmissionAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictSubmissionAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictSubmissionAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictSubmissionAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
