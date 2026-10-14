package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal lease threshold. */
public record SeasonalLeaseThresholdValidator(List<SeasonalLeaseThresholdRule> rules) {
    public List<String> validate(SeasonalLeaseThreshold item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalLeaseThresholdRule rule : rules) {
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

    public void requireValid(SeasonalLeaseThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalLeaseThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalLeaseThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
