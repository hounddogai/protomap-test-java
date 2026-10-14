package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a filing adjustment. */
public record FilingAdjustmentValidator(List<FilingAdjustmentRule> rules) {
    public List<String> validate(FilingAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (FilingAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FilingAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FilingAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FilingAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
