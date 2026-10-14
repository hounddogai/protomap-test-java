package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling statutory return threshold. */
public record RollingStatutoryReturnThresholdValidator(List<RollingStatutoryReturnThresholdRule> rules) {
    public List<String> validate(RollingStatutoryReturnThreshold item) {
        List<String> problems = new ArrayList<>();
        for (RollingStatutoryReturnThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingStatutoryReturnThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingStatutoryReturnThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingStatutoryReturnThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
