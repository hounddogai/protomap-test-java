package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission draft. */
public record SubmissionDraftValidator(List<SubmissionDraftRule> rules) {
    public List<String> validate(SubmissionDraft item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
