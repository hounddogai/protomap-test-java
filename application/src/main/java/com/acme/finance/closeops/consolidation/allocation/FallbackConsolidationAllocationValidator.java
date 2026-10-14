package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback consolidation allocation. */
public record FallbackConsolidationAllocationValidator(List<FallbackConsolidationAllocationRule> rules) {
    public List<String> validate(FallbackConsolidationAllocation item) {
        List<String> problems = new ArrayList<>();
        for (FallbackConsolidationAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackConsolidationAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackConsolidationAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackConsolidationAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
