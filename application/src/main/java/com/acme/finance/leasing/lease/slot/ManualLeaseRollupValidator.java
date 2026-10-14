package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual lease rollup. */
public record ManualLeaseRollupValidator(List<ManualLeaseRollupRule> rules) {
    public List<String> validate(ManualLeaseRollup item) {
        List<String> problems = new ArrayList<>();
        for (ManualLeaseRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualLeaseRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualLeaseRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualLeaseRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
