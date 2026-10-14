package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback plan version allocation. */
public record FallbackPlanVersionAllocationValidator(List<FallbackPlanVersionAllocationRule> rules) {
    public List<String> validate(FallbackPlanVersionAllocation item) {
        List<String> problems = new ArrayList<>();
        for (FallbackPlanVersionAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackPlanVersionAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackPlanVersionAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackPlanVersionAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
