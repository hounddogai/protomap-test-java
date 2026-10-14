package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization digest. */
public record AmortizationDigestValidator(List<AmortizationDigestRule> rules) {
    public List<String> validate(AmortizationDigest item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
