package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient policy breach assignment. */
public record LenientPolicyBreachAssignmentValidator(List<LenientPolicyBreachAssignmentRule> rules) {
    public List<String> validate(LenientPolicyBreachAssignment item) {
        List<String> problems = new ArrayList<>();
        for (LenientPolicyBreachAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientPolicyBreachAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientPolicyBreachAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientPolicyBreachAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
