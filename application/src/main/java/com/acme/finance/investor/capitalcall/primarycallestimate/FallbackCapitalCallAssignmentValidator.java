package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback capital call assignment. */
public record FallbackCapitalCallAssignmentValidator(List<FallbackCapitalCallAssignmentRule> rules) {
    public List<String> validate(FallbackCapitalCallAssignment item) {
        List<String> problems = new ArrayList<>();
        for (FallbackCapitalCallAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackCapitalCallAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackCapitalCallAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackCapitalCallAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
