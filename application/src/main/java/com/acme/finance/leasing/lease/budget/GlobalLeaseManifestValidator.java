package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global lease manifest. */
public record GlobalLeaseManifestValidator(List<GlobalLeaseManifestRule> rules) {
    public List<String> validate(GlobalLeaseManifest item) {
        List<String> problems = new ArrayList<>();
        for (GlobalLeaseManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalLeaseManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalLeaseManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalLeaseManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
