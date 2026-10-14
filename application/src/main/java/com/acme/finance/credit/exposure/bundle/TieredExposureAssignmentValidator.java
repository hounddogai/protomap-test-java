package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered exposure assignment. */
public record TieredExposureAssignmentValidator(List<TieredExposureAssignmentRule> rules) {
    public List<String> validate(TieredExposureAssignment item) {
        List<String> problems = new ArrayList<>();
        for (TieredExposureAssignmentRule rule : rules) {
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

    public void requireValid(TieredExposureAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredExposureAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredExposureAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
