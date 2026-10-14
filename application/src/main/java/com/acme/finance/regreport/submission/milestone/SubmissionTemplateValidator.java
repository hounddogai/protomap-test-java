package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission template. */
public record SubmissionTemplateValidator(List<SubmissionTemplateRule> rules) {
    public List<String> validate(SubmissionTemplate item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
