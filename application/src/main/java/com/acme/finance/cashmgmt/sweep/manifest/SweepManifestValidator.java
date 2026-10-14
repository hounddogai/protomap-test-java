package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep manifest. */
public record SweepManifestValidator(List<SweepManifestRule> rules) {
    public List<String> validate(SweepManifest item) {
        List<String> problems = new ArrayList<>();
        for (SweepManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
