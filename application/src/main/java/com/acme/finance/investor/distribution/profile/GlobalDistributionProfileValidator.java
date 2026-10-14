package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global distribution profile. */
public record GlobalDistributionProfileValidator(List<GlobalDistributionProfileRule> rules) {
    public List<String> validate(GlobalDistributionProfile item) {
        List<String> problems = new ArrayList<>();
        for (GlobalDistributionProfileRule rule : rules) {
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

    public void requireValid(GlobalDistributionProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalDistributionProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalDistributionProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
