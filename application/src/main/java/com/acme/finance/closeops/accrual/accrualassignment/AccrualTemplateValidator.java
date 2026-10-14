package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual template. */
public record AccrualTemplateValidator(List<AccrualTemplateRule> rules) {
    public List<String> validate(AccrualTemplate item) {
        List<String> problems = new ArrayList<>();
        for (AccrualTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
