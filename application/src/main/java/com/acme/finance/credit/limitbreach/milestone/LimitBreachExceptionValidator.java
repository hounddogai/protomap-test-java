package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach exception. */
public record LimitBreachExceptionValidator(List<LimitBreachExceptionRule> rules) {
    public List<String> validate(LimitBreachException item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
