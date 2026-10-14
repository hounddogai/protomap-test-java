package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched covenant target. */
public record BatchedCovenantTargetValidator(List<BatchedCovenantTargetRule> rules) {
    public List<String> validate(BatchedCovenantTarget item) {
        List<String> problems = new ArrayList<>();
        for (BatchedCovenantTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedCovenantTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedCovenantTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedCovenantTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
