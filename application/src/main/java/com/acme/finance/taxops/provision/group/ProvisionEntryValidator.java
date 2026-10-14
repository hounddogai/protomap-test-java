package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision entry. */
public record ProvisionEntryValidator(List<ProvisionEntryRule> rules) {
    public List<String> validate(ProvisionEntry item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
