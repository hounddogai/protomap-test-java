package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped exposure budget. */
public record CappedExposureBudgetValidator(List<CappedExposureBudgetRule> rules) {
    public List<String> validate(CappedExposureBudget item) {
        List<String> problems = new ArrayList<>();
        for (CappedExposureBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedExposureBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedExposureBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedExposureBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
