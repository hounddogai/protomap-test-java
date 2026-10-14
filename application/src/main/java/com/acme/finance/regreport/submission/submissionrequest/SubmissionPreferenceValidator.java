package com.acme.finance.regreport.submission.submissionrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission preference. */
public record SubmissionPreferenceValidator(List<SubmissionPreferenceRule> rules) {
    public List<String> validate(SubmissionPreference item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
