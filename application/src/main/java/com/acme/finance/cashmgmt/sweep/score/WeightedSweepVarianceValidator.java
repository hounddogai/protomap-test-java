package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted sweep variance. */
public record WeightedSweepVarianceValidator(List<WeightedSweepVarianceRule> rules) {
    public List<String> validate(WeightedSweepVariance item) {
        List<String> problems = new ArrayList<>();
        for (WeightedSweepVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedSweepVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedSweepVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedSweepVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
