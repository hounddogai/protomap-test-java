package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization policy. */
public record AmortizationPolicyValidator(List<AmortizationPolicyRule> rules) {
    public List<String> validate(AmortizationPolicy item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
