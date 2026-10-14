package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call estimate. */
public record CapitalCallEstimateValidator(List<CapitalCallEstimateRule> rules) {
    public List<String> validate(CapitalCallEstimate item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
