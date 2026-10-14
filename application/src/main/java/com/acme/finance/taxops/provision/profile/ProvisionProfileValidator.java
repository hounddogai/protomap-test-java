package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision profile. */
public record ProvisionProfileValidator(List<ProvisionProfileRule> rules) {
    public List<String> validate(ProvisionProfile item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
