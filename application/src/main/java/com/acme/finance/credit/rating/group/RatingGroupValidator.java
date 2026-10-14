package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rating group. */
public record RatingGroupValidator(List<RatingGroupRule> rules) {
    public List<String> validate(RatingGroup item) {
        List<String> problems = new ArrayList<>();
        for (RatingGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RatingGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RatingGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RatingGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
