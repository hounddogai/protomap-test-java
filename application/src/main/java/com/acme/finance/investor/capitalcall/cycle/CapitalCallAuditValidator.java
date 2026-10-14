package com.acme.finance.investor.capitalcall.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call audit. */
public record CapitalCallAuditValidator(List<CapitalCallAuditRule> rules) {
    public List<String> validate(CapitalCallAudit item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
