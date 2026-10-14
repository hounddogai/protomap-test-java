package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a policy breach exception. */
public record PolicyBreachExceptionValidator(List<PolicyBreachExceptionRule> rules) {
    public List<String> validate(PolicyBreachException item) {
        List<String> problems = new ArrayList<>();
        for (PolicyBreachExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PolicyBreachException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PolicyBreachException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PolicyBreachException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
