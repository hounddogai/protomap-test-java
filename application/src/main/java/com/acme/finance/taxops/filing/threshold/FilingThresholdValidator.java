package com.acme.finance.taxops.filing.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a filing threshold. */
public record FilingThresholdValidator(List<FilingThresholdRule> rules) {
    public List<String> validate(FilingThreshold item) {
        List<String> problems = new ArrayList<>();
        for (FilingThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FilingThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FilingThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FilingThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
