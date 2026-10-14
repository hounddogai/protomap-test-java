package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending variance policy. */
public record PendingVariancePolicyValidator(List<PendingVariancePolicyRule> rules) {
    public List<String> validate(PendingVariancePolicy item) {
        List<String> problems = new ArrayList<>();
        for (PendingVariancePolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingVariancePolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingVariancePolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingVariancePolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
