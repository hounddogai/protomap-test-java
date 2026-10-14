package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling statutory return estimate. */
public record RollingStatutoryReturnEstimateValidator(List<RollingStatutoryReturnEstimateRule> rules) {
    public List<String> validate(RollingStatutoryReturnEstimate item) {
        List<String> problems = new ArrayList<>();
        for (RollingStatutoryReturnEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingStatutoryReturnEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingStatutoryReturnEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingStatutoryReturnEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
