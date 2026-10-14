package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization claim. */
public record AmortizationClaimValidator(List<AmortizationClaimRule> rules) {
    public List<String> validate(AmortizationClaim item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
