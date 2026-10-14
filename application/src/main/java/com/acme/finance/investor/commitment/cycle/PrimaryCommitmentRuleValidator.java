package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary commitment rule. */
public record PrimaryCommitmentRuleValidator(List<PrimaryCommitmentRuleRule> rules) {
    public List<String> validate(PrimaryCommitmentRule item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryCommitmentRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryCommitmentRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryCommitmentRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryCommitmentRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
