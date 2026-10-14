package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive submission window. */
public record AdaptiveSubmissionWindowValidator(List<AdaptiveSubmissionWindowRule> rules) {
    public List<String> validate(AdaptiveSubmissionWindow item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveSubmissionWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveSubmissionWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveSubmissionWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveSubmissionWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
