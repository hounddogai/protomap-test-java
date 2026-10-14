package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close audit. */
public record PeriodCloseAuditValidator(List<PeriodCloseAuditRule> rules) {
    public List<String> validate(PeriodCloseAudit item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
