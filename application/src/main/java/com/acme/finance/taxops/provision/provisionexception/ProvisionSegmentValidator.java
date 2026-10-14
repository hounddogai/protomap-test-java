package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision segment. */
public record ProvisionSegmentValidator(List<ProvisionSegmentRule> rules) {
    public List<String> validate(ProvisionSegment item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
