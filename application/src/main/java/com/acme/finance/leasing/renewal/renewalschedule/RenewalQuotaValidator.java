package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal quota. */
public record RenewalQuotaValidator(List<RenewalQuotaRule> rules) {
    public List<String> validate(RenewalQuota item) {
        List<String> problems = new ArrayList<>();
        for (RenewalQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
