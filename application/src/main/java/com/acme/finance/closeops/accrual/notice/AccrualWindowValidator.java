package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual window. */
public record AccrualWindowValidator(List<AccrualWindowRule> rules) {
    public List<String> validate(AccrualWindow item) {
        List<String> problems = new ArrayList<>();
        for (AccrualWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
