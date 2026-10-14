package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal request. */
public record RenewalRequestValidator(List<RenewalRequestRule> rules) {
    public List<String> validate(RenewalRequest item) {
        List<String> problems = new ArrayList<>();
        for (RenewalRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
