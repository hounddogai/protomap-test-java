package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version milestone. */
public record PlanVersionMilestoneValidator(List<PlanVersionMilestoneRule> rules) {
    public List<String> validate(PlanVersionMilestone item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
