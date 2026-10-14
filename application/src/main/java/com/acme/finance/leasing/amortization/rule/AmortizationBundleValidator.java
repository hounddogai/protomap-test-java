package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization bundle. */
public record AmortizationBundleValidator(List<AmortizationBundleRule> rules) {
    public List<String> validate(AmortizationBundle item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
