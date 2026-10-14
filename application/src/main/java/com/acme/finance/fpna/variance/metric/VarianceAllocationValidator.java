package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a variance allocation. */
public record VarianceAllocationValidator(List<VarianceAllocationRule> rules) {
    public List<String> validate(VarianceAllocation item) {
        List<String> problems = new ArrayList<>();
        for (VarianceAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VarianceAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VarianceAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VarianceAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
