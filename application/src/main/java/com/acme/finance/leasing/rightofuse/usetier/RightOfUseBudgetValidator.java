package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use budget. */
public record RightOfUseBudgetValidator(List<RightOfUseBudgetRule> rules) {
    public List<String> validate(RightOfUseBudget item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
