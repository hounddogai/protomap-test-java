package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary consolidation profile. */
public record PrimaryConsolidationProfileValidator(List<PrimaryConsolidationProfileRule> rules) {
    public List<String> validate(PrimaryConsolidationProfile item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryConsolidationProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryConsolidationProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryConsolidationProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryConsolidationProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
