package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict tax return audit. */
public record StrictTaxReturnAuditValidator(List<StrictTaxReturnAuditRule> rules) {
    public List<String> validate(StrictTaxReturnAudit item) {
        List<String> problems = new ArrayList<>();
        for (StrictTaxReturnAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictTaxReturnAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictTaxReturnAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictTaxReturnAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
