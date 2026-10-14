package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal limit breach segment. */
public record SeasonalLimitBreachSegmentValidator(List<SeasonalLimitBreachSegmentRule> rules) {
    public List<String> validate(SeasonalLimitBreachSegment item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalLimitBreachSegmentRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(SeasonalLimitBreachSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalLimitBreachSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalLimitBreachSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
