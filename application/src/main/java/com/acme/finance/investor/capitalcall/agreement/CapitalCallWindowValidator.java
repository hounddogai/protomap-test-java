package com.acme.finance.investor.capitalcall.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call window. */
public record CapitalCallWindowValidator(List<CapitalCallWindowRule> rules) {
    public List<String> validate(CapitalCallWindow item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
