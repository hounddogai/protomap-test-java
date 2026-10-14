package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending exposure budget. */
public record PendingExposureBudgetValidator(List<PendingExposureBudgetRule> rules) {
    public List<String> validate(PendingExposureBudget item) {
        List<String> problems = new ArrayList<>();
        for (PendingExposureBudgetRule rule : rules) {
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

    public void requireValid(PendingExposureBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingExposureBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingExposureBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
