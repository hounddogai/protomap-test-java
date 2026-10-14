package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close score. */
public record PeriodCloseScoreValidator(List<PeriodCloseScoreRule> rules) {
    public List<String> validate(PeriodCloseScore item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
