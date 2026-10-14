package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending right of use allocation. */
public record PendingRightOfUseAllocationValidator(List<PendingRightOfUseAllocationRule> rules) {
    public List<String> validate(PendingRightOfUseAllocation item) {
        List<String> problems = new ArrayList<>();
        for (PendingRightOfUseAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingRightOfUseAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingRightOfUseAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingRightOfUseAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
