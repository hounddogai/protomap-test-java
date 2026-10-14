package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call manifest. */
public record CapitalCallManifestValidator(List<CapitalCallManifestRule> rules) {
    public List<String> validate(CapitalCallManifest item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
