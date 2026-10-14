package com.acme.finance.regreport.submission.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission digest. */
public record SubmissionDigestValidator(List<SubmissionDigestRule> rules) {
    public List<String> validate(SubmissionDigest item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
