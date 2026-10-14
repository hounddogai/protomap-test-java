package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional elimination policy. */
public record RegionalEliminationPolicyValidator(List<RegionalEliminationPolicyRule> rules) {
    public List<String> validate(RegionalEliminationPolicy item) {
        List<String> problems = new ArrayList<>();
        for (RegionalEliminationPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalEliminationPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalEliminationPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalEliminationPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
