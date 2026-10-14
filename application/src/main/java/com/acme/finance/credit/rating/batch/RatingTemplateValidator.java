package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rating template. */
public record RatingTemplateValidator(List<RatingTemplateRule> rules) {
    public List<String> validate(RatingTemplate item) {
        List<String> problems = new ArrayList<>();
        for (RatingTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RatingTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RatingTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RatingTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
