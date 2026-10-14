package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling lease preference. */
public record RollingLeasePreferenceValidator(List<RollingLeasePreferenceRule> rules) {
    public List<String> validate(RollingLeasePreference item) {
        List<String> problems = new ArrayList<>();
        for (RollingLeasePreferenceRule rule : rules) {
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

    public void requireValid(RollingLeasePreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingLeasePreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingLeasePreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
