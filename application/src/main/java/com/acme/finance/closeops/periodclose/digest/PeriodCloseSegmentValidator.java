package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close segment. */
public record PeriodCloseSegmentValidator(List<PeriodCloseSegmentRule> rules) {
    public List<String> validate(PeriodCloseSegment item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
