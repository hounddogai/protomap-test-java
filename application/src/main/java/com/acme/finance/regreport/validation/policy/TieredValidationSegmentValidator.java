package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered validation segment. */
public record TieredValidationSegmentValidator(List<TieredValidationSegmentRule> rules) {
    public List<String> validate(TieredValidationSegment item) {
        List<String> problems = new ArrayList<>();
        for (TieredValidationSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredValidationSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredValidationSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredValidationSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
