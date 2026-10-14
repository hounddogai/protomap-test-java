package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral budget. */
public record DeferralBudgetValidator(List<DeferralBudgetRule> rules) {
    public List<String> validate(DeferralBudget item) {
        List<String> problems = new ArrayList<>();
        for (DeferralBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
