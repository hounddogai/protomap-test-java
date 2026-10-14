package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy variance claim. */
public record LegacyVarianceClaimValidator(List<LegacyVarianceClaimRule> rules) {
    public List<String> validate(LegacyVarianceClaim item) {
        List<String> problems = new ArrayList<>();
        for (LegacyVarianceClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyVarianceClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyVarianceClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyVarianceClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
