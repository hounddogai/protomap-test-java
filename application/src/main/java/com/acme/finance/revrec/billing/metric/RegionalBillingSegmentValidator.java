package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional billing segment. */
public record RegionalBillingSegmentValidator(List<RegionalBillingSegmentRule> rules) {
    public List<String> validate(RegionalBillingSegment item) {
        List<String> problems = new ArrayList<>();
        for (RegionalBillingSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalBillingSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalBillingSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalBillingSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
