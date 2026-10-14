package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global filing audit. */
public record GlobalFilingAuditValidator(List<GlobalFilingAuditRule> rules) {
    public List<String> validate(GlobalFilingAudit item) {
        List<String> problems = new ArrayList<>();
        for (GlobalFilingAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalFilingAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalFilingAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalFilingAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
