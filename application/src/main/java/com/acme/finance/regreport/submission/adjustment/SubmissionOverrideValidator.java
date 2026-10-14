package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission override. */
public record SubmissionOverrideValidator(List<SubmissionOverrideRule> rules) {
    public List<String> validate(SubmissionOverride item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
