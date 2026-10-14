package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary limit breach segment. */
public record PrimaryLimitBreachSegmentValidator(List<PrimaryLimitBreachSegmentRule> rules) {
    public List<String> validate(PrimaryLimitBreachSegment item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryLimitBreachSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryLimitBreachSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryLimitBreachSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryLimitBreachSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
