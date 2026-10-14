package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled statutory return estimate. */
public record ScheduledStatutoryReturnEstimateValidator(List<ScheduledStatutoryReturnEstimateRule> rules) {
    public List<String> validate(ScheduledStatutoryReturnEstimate item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledStatutoryReturnEstimateRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(ScheduledStatutoryReturnEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledStatutoryReturnEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledStatutoryReturnEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
