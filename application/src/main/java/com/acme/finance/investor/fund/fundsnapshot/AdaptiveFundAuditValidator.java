package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive fund audit. */
public record AdaptiveFundAuditValidator(List<AdaptiveFundAuditRule> rules) {
    public List<String> validate(AdaptiveFundAudit item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveFundAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveFundAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveFundAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveFundAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
