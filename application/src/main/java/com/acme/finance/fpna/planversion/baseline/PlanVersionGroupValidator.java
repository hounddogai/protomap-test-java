package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version group. */
public record PlanVersionGroupValidator(List<PlanVersionGroupRule> rules) {
    public List<String> validate(PlanVersionGroup item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
