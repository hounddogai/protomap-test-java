package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global limit breach audit. */
public record GlobalLimitBreachAuditValidator(List<GlobalLimitBreachAuditRule> rules) {
    public List<String> validate(GlobalLimitBreachAudit item) {
        List<String> problems = new ArrayList<>();
        for (GlobalLimitBreachAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalLimitBreachAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalLimitBreachAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalLimitBreachAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
