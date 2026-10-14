package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation variance. */
public record AllocationVarianceValidator(List<AllocationVarianceRule> rules) {
    public List<String> validate(AllocationVariance item) {
        List<String> problems = new ArrayList<>();
        for (AllocationVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
