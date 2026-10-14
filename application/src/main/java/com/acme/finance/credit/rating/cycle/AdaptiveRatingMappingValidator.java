package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive rating mapping. */
public record AdaptiveRatingMappingValidator(List<AdaptiveRatingMappingRule> rules) {
    public List<String> validate(AdaptiveRatingMapping item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveRatingMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveRatingMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveRatingMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveRatingMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
