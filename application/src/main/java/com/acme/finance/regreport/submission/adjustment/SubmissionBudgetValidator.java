package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission budget. */
public record SubmissionBudgetValidator(List<SubmissionBudgetRule> rules) {
    public List<String> validate(SubmissionBudget item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
