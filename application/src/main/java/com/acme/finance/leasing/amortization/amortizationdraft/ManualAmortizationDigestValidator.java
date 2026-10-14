package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual amortization digest. */
public record ManualAmortizationDigestValidator(List<ManualAmortizationDigestRule> rules) {
    public List<String> validate(ManualAmortizationDigest item) {
        List<String> problems = new ArrayList<>();
        for (ManualAmortizationDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualAmortizationDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualAmortizationDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualAmortizationDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
