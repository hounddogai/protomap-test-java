package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict validation score. */
public record StrictValidationScoreValidator(List<StrictValidationScoreRule> rules) {
    public List<String> validate(StrictValidationScore item) {
        List<String> problems = new ArrayList<>();
        for (StrictValidationScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictValidationScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictValidationScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictValidationScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
