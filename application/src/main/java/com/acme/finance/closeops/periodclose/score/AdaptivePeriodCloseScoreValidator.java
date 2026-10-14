package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive period close score. */
public record AdaptivePeriodCloseScoreValidator(List<AdaptivePeriodCloseScoreRule> rules) {
    public List<String> validate(AdaptivePeriodCloseScore item) {
        List<String> problems = new ArrayList<>();
        for (AdaptivePeriodCloseScoreRule rule : rules) {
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

    public void requireValid(AdaptivePeriodCloseScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptivePeriodCloseScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptivePeriodCloseScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
