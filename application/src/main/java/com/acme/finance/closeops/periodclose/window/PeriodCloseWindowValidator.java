package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close window. */
public record PeriodCloseWindowValidator(List<PeriodCloseWindowRule> rules) {
    public List<String> validate(PeriodCloseWindow item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
