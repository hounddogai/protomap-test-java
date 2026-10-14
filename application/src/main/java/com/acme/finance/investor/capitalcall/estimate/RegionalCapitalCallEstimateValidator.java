package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional capital call estimate. */
public record RegionalCapitalCallEstimateValidator(List<RegionalCapitalCallEstimateRule> rules) {
    public List<String> validate(RegionalCapitalCallEstimate item) {
        List<String> problems = new ArrayList<>();
        for (RegionalCapitalCallEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalCapitalCallEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalCapitalCallEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalCapitalCallEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
