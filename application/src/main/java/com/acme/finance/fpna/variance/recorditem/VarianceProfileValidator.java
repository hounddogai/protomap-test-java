package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a variance profile. */
public record VarianceProfileValidator(List<VarianceProfileRule> rules) {
    public List<String> validate(VarianceProfile item) {
        List<String> problems = new ArrayList<>();
        for (VarianceProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VarianceProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VarianceProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VarianceProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
