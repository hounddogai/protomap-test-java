package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled consolidation allocation. */
public record ScheduledConsolidationAllocationValidator(List<ScheduledConsolidationAllocationRule> rules) {
    public List<String> validate(ScheduledConsolidationAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledConsolidationAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledConsolidationAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledConsolidationAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledConsolidationAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
