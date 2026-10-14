package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision group. */
public record ProvisionGroupValidator(List<ProvisionGroupRule> rules) {
    public List<String> validate(ProvisionGroup item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
