package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call variance. */
public record CapitalCallVarianceValidator(List<CapitalCallVarianceRule> rules) {
    public List<String> validate(CapitalCallVariance item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
