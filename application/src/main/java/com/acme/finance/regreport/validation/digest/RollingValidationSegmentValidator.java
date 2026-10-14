package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling validation segment. */
public record RollingValidationSegmentValidator(List<RollingValidationSegmentRule> rules) {
    public List<String> validate(RollingValidationSegment item) {
        List<String> problems = new ArrayList<>();
        for (RollingValidationSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingValidationSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingValidationSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingValidationSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
