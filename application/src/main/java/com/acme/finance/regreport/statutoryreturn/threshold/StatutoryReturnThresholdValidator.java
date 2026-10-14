package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return threshold. */
public record StatutoryReturnThresholdValidator(List<StatutoryReturnThresholdRule> rules) {
    public List<String> validate(StatutoryReturnThreshold item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
