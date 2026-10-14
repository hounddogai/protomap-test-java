package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback variance manifest. */
public record FallbackVarianceManifestValidator(List<FallbackVarianceManifestRule> rules) {
    public List<String> validate(FallbackVarianceManifest item) {
        List<String> problems = new ArrayList<>();
        for (FallbackVarianceManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackVarianceManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackVarianceManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackVarianceManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
