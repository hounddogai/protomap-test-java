package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling capital call estimate. */
public record RollingCapitalCallEstimateValidator(List<RollingCapitalCallEstimateRule> rules) {
    public List<String> validate(RollingCapitalCallEstimate item) {
        List<String> problems = new ArrayList<>();
        for (RollingCapitalCallEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingCapitalCallEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingCapitalCallEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingCapitalCallEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
