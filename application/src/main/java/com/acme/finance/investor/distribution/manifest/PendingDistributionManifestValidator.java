package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending distribution manifest. */
public record PendingDistributionManifestValidator(List<PendingDistributionManifestRule> rules) {
    public List<String> validate(PendingDistributionManifest item) {
        List<String> problems = new ArrayList<>();
        for (PendingDistributionManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingDistributionManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingDistributionManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingDistributionManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
