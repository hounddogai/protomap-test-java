package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending capital call estimate. */
public record PendingCapitalCallEstimateValidator(List<PendingCapitalCallEstimateRule> rules) {
    public List<String> validate(PendingCapitalCallEstimate item) {
        List<String> problems = new ArrayList<>();
        for (PendingCapitalCallEstimateRule rule : rules) {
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

    public void requireValid(PendingCapitalCallEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingCapitalCallEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingCapitalCallEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
