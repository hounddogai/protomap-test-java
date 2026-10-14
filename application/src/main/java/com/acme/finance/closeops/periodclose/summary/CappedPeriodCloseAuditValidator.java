package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped period close audit. */
public record CappedPeriodCloseAuditValidator(List<CappedPeriodCloseAuditRule> rules) {
    public List<String> validate(CappedPeriodCloseAudit item) {
        List<String> problems = new ArrayList<>();
        for (CappedPeriodCloseAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedPeriodCloseAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedPeriodCloseAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedPeriodCloseAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
