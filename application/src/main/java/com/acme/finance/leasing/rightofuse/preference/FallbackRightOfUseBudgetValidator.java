package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback right of use budget. */
public record FallbackRightOfUseBudgetValidator(List<FallbackRightOfUseBudgetRule> rules) {
    public List<String> validate(FallbackRightOfUseBudget item) {
        List<String> problems = new ArrayList<>();
        for (FallbackRightOfUseBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackRightOfUseBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackRightOfUseBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackRightOfUseBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
