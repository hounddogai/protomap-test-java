package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call exception. */
public record CapitalCallExceptionValidator(List<CapitalCallExceptionRule> rules) {
    public List<String> validate(CapitalCallException item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
