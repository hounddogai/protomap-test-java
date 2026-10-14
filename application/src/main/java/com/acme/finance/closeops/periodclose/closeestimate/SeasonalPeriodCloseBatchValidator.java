package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal period close batch. */
public record SeasonalPeriodCloseBatchValidator(List<SeasonalPeriodCloseBatchRule> rules) {
    public List<String> validate(SeasonalPeriodCloseBatch item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPeriodCloseBatchRule rule : rules) {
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

    public void requireValid(SeasonalPeriodCloseBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPeriodCloseBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPeriodCloseBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
