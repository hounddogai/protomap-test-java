package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive validation schedule. */
public record AdaptiveValidationScheduleValidator(List<AdaptiveValidationScheduleRule> rules) {
    public List<String> validate(AdaptiveValidationSchedule item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveValidationScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveValidationSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveValidationSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveValidationSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
