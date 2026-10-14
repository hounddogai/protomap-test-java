package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional right of use budget. */
public record RegionalRightOfUseBudgetValidator(List<RegionalRightOfUseBudgetRule> rules) {
    public List<String> validate(RegionalRightOfUseBudget item) {
        List<String> problems = new ArrayList<>();
        for (RegionalRightOfUseBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalRightOfUseBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalRightOfUseBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalRightOfUseBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
