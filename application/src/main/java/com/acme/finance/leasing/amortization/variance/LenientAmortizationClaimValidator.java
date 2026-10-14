package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient amortization claim. */
public record LenientAmortizationClaimValidator(List<LenientAmortizationClaimRule> rules) {
    public List<String> validate(LenientAmortizationClaim item) {
        List<String> problems = new ArrayList<>();
        for (LenientAmortizationClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientAmortizationClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientAmortizationClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientAmortizationClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
