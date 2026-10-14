package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral assignment. */
public record CollateralAssignmentValidator(List<CollateralAssignmentRule> rules) {
    public List<String> validate(CollateralAssignment item) {
        List<String> problems = new ArrayList<>();
        for (CollateralAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
