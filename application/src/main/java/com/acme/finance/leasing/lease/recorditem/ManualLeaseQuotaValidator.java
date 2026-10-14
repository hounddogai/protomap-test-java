package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual lease quota. */
public record ManualLeaseQuotaValidator(List<ManualLeaseQuotaRule> rules) {
    public List<String> validate(ManualLeaseQuota item) {
        List<String> problems = new ArrayList<>();
        for (ManualLeaseQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualLeaseQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualLeaseQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualLeaseQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
