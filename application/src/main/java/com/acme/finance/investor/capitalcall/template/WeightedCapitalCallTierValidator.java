package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted capital call tier. */
public record WeightedCapitalCallTierValidator(List<WeightedCapitalCallTierRule> rules) {
    public List<String> validate(WeightedCapitalCallTier item) {
        List<String> problems = new ArrayList<>();
        for (WeightedCapitalCallTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedCapitalCallTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedCapitalCallTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedCapitalCallTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
