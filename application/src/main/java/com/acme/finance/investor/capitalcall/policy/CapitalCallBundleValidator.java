package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call bundle. */
public record CapitalCallBundleValidator(List<CapitalCallBundleRule> rules) {
    public List<String> validate(CapitalCallBundle item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
