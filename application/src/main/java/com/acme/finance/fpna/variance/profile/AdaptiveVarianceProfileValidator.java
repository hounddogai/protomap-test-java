package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive variance profile. */
public record AdaptiveVarianceProfileValidator(List<AdaptiveVarianceProfileRule> rules) {
    public List<String> validate(AdaptiveVarianceProfile item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveVarianceProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveVarianceProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveVarianceProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveVarianceProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
