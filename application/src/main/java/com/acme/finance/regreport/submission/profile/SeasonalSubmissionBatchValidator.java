package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal submission batch. */
public record SeasonalSubmissionBatchValidator(List<SeasonalSubmissionBatchRule> rules) {
    public List<String> validate(SeasonalSubmissionBatch item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalSubmissionBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalSubmissionBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalSubmissionBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalSubmissionBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
