package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled plan version rollup. */
public record ScheduledPlanVersionRollupValidator(List<ScheduledPlanVersionRollupRule> rules) {
    public List<String> validate(ScheduledPlanVersionRollup item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPlanVersionRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledPlanVersionRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPlanVersionRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPlanVersionRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
