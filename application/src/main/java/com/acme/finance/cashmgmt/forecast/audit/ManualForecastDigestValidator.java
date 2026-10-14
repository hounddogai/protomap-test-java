package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual forecast digest. */
public record ManualForecastDigestValidator(List<ManualForecastDigestRule> rules) {
    public List<String> validate(ManualForecastDigest item) {
        List<String> problems = new ArrayList<>();
        for (ManualForecastDigestRule rule : rules) {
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

    public void requireValid(ManualForecastDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualForecastDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualForecastDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
