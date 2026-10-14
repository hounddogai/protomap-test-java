package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual statutory return score. */
public record ManualStatutoryReturnScoreValidator(List<ManualStatutoryReturnScoreRule> rules) {
    public List<String> validate(ManualStatutoryReturnScore item) {
        List<String> problems = new ArrayList<>();
        for (ManualStatutoryReturnScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualStatutoryReturnScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualStatutoryReturnScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualStatutoryReturnScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
