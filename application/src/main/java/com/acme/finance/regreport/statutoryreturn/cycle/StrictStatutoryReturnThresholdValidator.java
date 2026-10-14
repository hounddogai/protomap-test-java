package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict statutory return threshold. */
public record StrictStatutoryReturnThresholdValidator(List<StrictStatutoryReturnThresholdRule> rules) {
    public List<String> validate(StrictStatutoryReturnThreshold item) {
        List<String> problems = new ArrayList<>();
        for (StrictStatutoryReturnThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictStatutoryReturnThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictStatutoryReturnThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictStatutoryReturnThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
