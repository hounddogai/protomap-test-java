package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a submission slot. */
public record SubmissionSlotValidator(List<SubmissionSlotRule> rules) {
    public List<String> validate(SubmissionSlot item) {
        List<String> problems = new ArrayList<>();
        for (SubmissionSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SubmissionSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SubmissionSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SubmissionSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
