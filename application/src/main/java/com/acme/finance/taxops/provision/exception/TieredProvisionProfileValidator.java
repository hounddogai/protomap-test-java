package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered provision profile. */
public record TieredProvisionProfileValidator(List<TieredProvisionProfileRule> rules) {
    public List<String> validate(TieredProvisionProfile item) {
        List<String> problems = new ArrayList<>();
        for (TieredProvisionProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredProvisionProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredProvisionProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredProvisionProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
