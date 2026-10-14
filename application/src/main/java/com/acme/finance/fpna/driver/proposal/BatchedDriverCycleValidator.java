package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched driver cycle. */
public record BatchedDriverCycleValidator(List<BatchedDriverCycleRule> rules) {
    public List<String> validate(BatchedDriverCycle item) {
        List<String> problems = new ArrayList<>();
        for (BatchedDriverCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedDriverCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedDriverCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedDriverCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
