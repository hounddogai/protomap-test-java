package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close rollup. */
public record PeriodCloseRollupValidator(List<PeriodCloseRollupRule> rules) {
    public List<String> validate(PeriodCloseRollup item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
