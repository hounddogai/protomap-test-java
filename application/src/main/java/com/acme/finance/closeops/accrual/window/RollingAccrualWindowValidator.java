package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling accrual window. */
public record RollingAccrualWindowValidator(List<RollingAccrualWindowRule> rules) {
    public List<String> validate(RollingAccrualWindow item) {
        List<String> problems = new ArrayList<>();
        for (RollingAccrualWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingAccrualWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingAccrualWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingAccrualWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
