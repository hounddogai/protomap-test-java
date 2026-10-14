package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision mapping. */
public record ProvisionMappingValidator(List<ProvisionMappingRule> rules) {
    public List<String> validate(ProvisionMapping item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
