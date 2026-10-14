package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision cycle. */
public record ProvisionCycleValidator(List<ProvisionCycleRule> rules) {
    public List<String> validate(ProvisionCycle item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
