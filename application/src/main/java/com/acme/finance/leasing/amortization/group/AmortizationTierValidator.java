package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization tier. */
public record AmortizationTierValidator(List<AmortizationTierRule> rules) {
    public List<String> validate(AmortizationTier item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
