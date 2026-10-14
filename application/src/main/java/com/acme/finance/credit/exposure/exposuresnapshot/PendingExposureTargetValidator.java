package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending exposure target. */
public record PendingExposureTargetValidator(List<PendingExposureTargetRule> rules) {
    public List<String> validate(PendingExposureTarget item) {
        List<String> problems = new ArrayList<>();
        for (PendingExposureTargetRule rule : rules) {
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

    public void requireValid(PendingExposureTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingExposureTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingExposureTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
