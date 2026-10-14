package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled filing profile. */
public record ScheduledFilingProfileValidator(List<ScheduledFilingProfileRule> rules) {
    public List<String> validate(ScheduledFilingProfile item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledFilingProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledFilingProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledFilingProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledFilingProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
