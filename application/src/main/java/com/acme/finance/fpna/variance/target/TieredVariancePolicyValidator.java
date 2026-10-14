package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered variance policy. */
public record TieredVariancePolicyValidator(List<TieredVariancePolicyRule> rules) {
    public List<String> validate(TieredVariancePolicy item) {
        List<String> problems = new ArrayList<>();
        for (TieredVariancePolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredVariancePolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredVariancePolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredVariancePolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
