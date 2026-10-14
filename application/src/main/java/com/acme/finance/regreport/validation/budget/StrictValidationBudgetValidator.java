package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict validation budget. */
public record StrictValidationBudgetValidator(List<StrictValidationBudgetRule> rules) {
    public List<String> validate(StrictValidationBudget item) {
        List<String> problems = new ArrayList<>();
        for (StrictValidationBudgetRule rule : rules) {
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

    public void requireValid(StrictValidationBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictValidationBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictValidationBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
