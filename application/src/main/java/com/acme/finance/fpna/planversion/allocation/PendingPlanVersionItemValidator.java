package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending plan version item. */
public record PendingPlanVersionItemValidator(List<PendingPlanVersionItemRule> rules) {
    public List<String> validate(PendingPlanVersionItem item) {
        List<String> problems = new ArrayList<>();
        for (PendingPlanVersionItemRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingPlanVersionItem item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingPlanVersionItem> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingPlanVersionItem item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
