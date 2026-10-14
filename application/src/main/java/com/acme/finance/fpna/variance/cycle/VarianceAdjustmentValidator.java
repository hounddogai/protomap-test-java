package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a variance adjustment. */
public record VarianceAdjustmentValidator(List<VarianceAdjustmentRule> rules) {
    public List<String> validate(VarianceAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (VarianceAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VarianceAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VarianceAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VarianceAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
