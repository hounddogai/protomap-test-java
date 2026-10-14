package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted nexus digest. */
public record WeightedNexusDigestValidator(List<WeightedNexusDigestRule> rules) {
    public List<String> validate(WeightedNexusDigest item) {
        List<String> problems = new ArrayList<>();
        for (WeightedNexusDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedNexusDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedNexusDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedNexusDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
