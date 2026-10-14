package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending provision profile. */
public record PendingProvisionProfileValidator(List<PendingProvisionProfileRule> rules) {
    public List<String> validate(PendingProvisionProfile item) {
        List<String> problems = new ArrayList<>();
        for (PendingProvisionProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingProvisionProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingProvisionProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingProvisionProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
