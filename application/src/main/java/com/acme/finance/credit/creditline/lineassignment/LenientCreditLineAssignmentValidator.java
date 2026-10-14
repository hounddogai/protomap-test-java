package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient credit line assignment. */
public record LenientCreditLineAssignmentValidator(List<LenientCreditLineAssignmentRule> rules) {
    public List<String> validate(LenientCreditLineAssignment item) {
        List<String> problems = new ArrayList<>();
        for (LenientCreditLineAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientCreditLineAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientCreditLineAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientCreditLineAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
