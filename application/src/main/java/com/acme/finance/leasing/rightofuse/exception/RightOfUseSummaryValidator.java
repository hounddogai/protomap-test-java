package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use summary. */
public record RightOfUseSummaryValidator(List<RightOfUseSummaryRule> rules) {
    public List<String> validate(RightOfUseSummary item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
