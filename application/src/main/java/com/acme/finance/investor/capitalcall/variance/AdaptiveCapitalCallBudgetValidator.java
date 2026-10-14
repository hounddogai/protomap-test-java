package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive capital call budget. */
public record AdaptiveCapitalCallBudgetValidator(List<AdaptiveCapitalCallBudgetRule> rules) {
    public List<String> validate(AdaptiveCapitalCallBudget item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveCapitalCallBudgetRule rule : rules) {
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

    public void requireValid(AdaptiveCapitalCallBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveCapitalCallBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveCapitalCallBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
