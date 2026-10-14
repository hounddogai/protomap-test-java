package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict submission exception. */
public record StrictSubmissionExceptionValidator(List<StrictSubmissionExceptionRule> rules) {
    public List<String> validate(StrictSubmissionException item) {
        List<String> problems = new ArrayList<>();
        for (StrictSubmissionExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictSubmissionException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictSubmissionException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictSubmissionException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
