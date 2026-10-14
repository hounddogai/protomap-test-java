package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy pool manifest. */
public record LegacyPoolManifestValidator(List<LegacyPoolManifestRule> rules) {
    public List<String> validate(LegacyPoolManifest item) {
        List<String> problems = new ArrayList<>();
        for (LegacyPoolManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyPoolManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyPoolManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyPoolManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
