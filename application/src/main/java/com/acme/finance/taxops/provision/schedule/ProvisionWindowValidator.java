package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision window. */
public record ProvisionWindowValidator(List<ProvisionWindowRule> rules) {
    public List<String> validate(ProvisionWindow item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
