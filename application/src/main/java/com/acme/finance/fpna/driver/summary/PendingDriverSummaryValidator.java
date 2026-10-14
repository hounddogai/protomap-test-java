package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending driver summary. */
public record PendingDriverSummaryValidator(List<PendingDriverSummaryRule> rules) {
    public List<String> validate(PendingDriverSummary item) {
        List<String> problems = new ArrayList<>();
        for (PendingDriverSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingDriverSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingDriverSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingDriverSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
