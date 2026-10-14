package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary rating override. */
public record PrimaryRatingOverrideValidator(List<PrimaryRatingOverrideRule> rules) {
    public List<String> validate(PrimaryRatingOverride item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryRatingOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryRatingOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryRatingOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryRatingOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
