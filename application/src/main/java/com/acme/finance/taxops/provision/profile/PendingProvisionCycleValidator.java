package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending provision cycle. */
public record PendingProvisionCycleValidator(List<PendingProvisionCycleRule> rules) {
    public List<String> validate(PendingProvisionCycle item) {
        List<String> problems = new ArrayList<>();
        for (PendingProvisionCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingProvisionCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingProvisionCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingProvisionCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
