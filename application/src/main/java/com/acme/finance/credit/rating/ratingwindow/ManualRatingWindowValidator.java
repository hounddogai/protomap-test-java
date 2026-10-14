package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual rating window. */
public record ManualRatingWindowValidator(List<ManualRatingWindowRule> rules) {
    public List<String> validate(ManualRatingWindow item) {
        List<String> problems = new ArrayList<>();
        for (ManualRatingWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualRatingWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualRatingWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualRatingWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
