package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return score. */
public record StatutoryReturnScoreValidator(List<StatutoryReturnScoreRule> rules) {
    public List<String> validate(StatutoryReturnScore item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
