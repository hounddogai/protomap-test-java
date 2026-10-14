package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization mapping. */
public record AmortizationMappingValidator(List<AmortizationMappingRule> rules) {
    public List<String> validate(AmortizationMapping item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
