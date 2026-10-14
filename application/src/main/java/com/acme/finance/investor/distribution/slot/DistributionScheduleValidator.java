package com.acme.finance.investor.distribution.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution schedule. */
public record DistributionScheduleValidator(List<DistributionScheduleRule> rules) {
    public List<String> validate(DistributionSchedule item) {
        List<String> problems = new ArrayList<>();
        for (DistributionScheduleRule rule : rules) {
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

    public void requireValid(DistributionSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
