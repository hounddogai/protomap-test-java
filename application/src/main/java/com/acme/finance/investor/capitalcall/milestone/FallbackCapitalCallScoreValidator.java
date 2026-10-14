package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback capital call score. */
public record FallbackCapitalCallScoreValidator(List<FallbackCapitalCallScoreRule> rules) {
    public List<String> validate(FallbackCapitalCallScore item) {
        List<String> problems = new ArrayList<>();
        for (FallbackCapitalCallScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackCapitalCallScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackCapitalCallScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackCapitalCallScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
