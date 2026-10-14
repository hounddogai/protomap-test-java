package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close record. */
public record PeriodCloseRecordValidator(List<PeriodCloseRecordRule> rules) {
    public List<String> validate(PeriodCloseRecord item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
