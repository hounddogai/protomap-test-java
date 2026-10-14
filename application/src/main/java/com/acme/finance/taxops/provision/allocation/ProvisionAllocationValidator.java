package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision allocation. */
public record ProvisionAllocationValidator(List<ProvisionAllocationRule> rules) {
    public List<String> validate(ProvisionAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
