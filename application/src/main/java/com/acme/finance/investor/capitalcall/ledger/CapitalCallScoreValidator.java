package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call score. */
public record CapitalCallScoreValidator(List<CapitalCallScoreRule> rules) {
    public List<String> validate(CapitalCallScore item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
