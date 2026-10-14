package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization profile. */
public record AmortizationProfileValidator(List<AmortizationProfileRule> rules) {
    public List<String> validate(AmortizationProfile item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
