package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default credit line assignment. */
public record DefaultCreditLineAssignmentValidator(List<DefaultCreditLineAssignmentRule> rules) {
    public List<String> validate(DefaultCreditLineAssignment item) {
        List<String> problems = new ArrayList<>();
        for (DefaultCreditLineAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultCreditLineAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultCreditLineAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultCreditLineAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
