package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution manifest. */
public record DistributionManifestValidator(List<DistributionManifestRule> rules) {
    public List<String> validate(DistributionManifest item) {
        List<String> problems = new ArrayList<>();
        for (DistributionManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
