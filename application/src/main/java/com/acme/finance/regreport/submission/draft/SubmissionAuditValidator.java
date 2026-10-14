package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission audit. */
public record SubmissionAuditValidator(List<SubmissionAuditRule> rules) {
    public List<String> validate(SubmissionAudit item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
