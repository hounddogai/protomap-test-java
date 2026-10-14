package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional lease quota. */
public record RegionalLeaseQuotaValidator(List<RegionalLeaseQuotaRule> rules) {
    public List<String> validate(RegionalLeaseQuota item) {
        List<String> problems = new ArrayList<>();
        for (RegionalLeaseQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalLeaseQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalLeaseQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalLeaseQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
