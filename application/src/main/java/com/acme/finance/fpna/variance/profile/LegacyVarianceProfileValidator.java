package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy variance profile. */
public record LegacyVarianceProfileValidator(List<LegacyVarianceProfileRule> rules) {
    public List<String> validate(LegacyVarianceProfile item) {
        List<String> problems = new ArrayList<>();
        for (LegacyVarianceProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyVarianceProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyVarianceProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyVarianceProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
