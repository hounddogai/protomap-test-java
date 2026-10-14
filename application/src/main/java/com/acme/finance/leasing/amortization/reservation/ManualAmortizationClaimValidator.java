package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual amortization claim. */
public record ManualAmortizationClaimValidator(List<ManualAmortizationClaimRule> rules) {
    public List<String> validate(ManualAmortizationClaim item) {
        List<String> problems = new ArrayList<>();
        for (ManualAmortizationClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualAmortizationClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualAmortizationClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualAmortizationClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
