package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version allocation. */
public record PlanVersionAllocationValidator(List<PlanVersionAllocationRule> rules) {
    public List<String> validate(PlanVersionAllocation item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
