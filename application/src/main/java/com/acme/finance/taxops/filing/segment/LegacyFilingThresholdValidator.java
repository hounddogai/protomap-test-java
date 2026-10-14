package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy filing threshold. */
public record LegacyFilingThresholdValidator(List<LegacyFilingThresholdRule> rules) {
    public List<String> validate(LegacyFilingThreshold item) {
        List<String> problems = new ArrayList<>();
        for (LegacyFilingThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyFilingThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyFilingThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyFilingThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
