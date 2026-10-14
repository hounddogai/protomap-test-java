package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close draft. */
public record PeriodCloseDraftValidator(List<PeriodCloseDraftRule> rules) {
    public List<String> validate(PeriodCloseDraft item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
