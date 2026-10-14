package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus audit. */
public record NexusAuditValidator(List<NexusAuditRule> rules) {
    public List<String> validate(NexusAudit item) {
        List<String> problems = new ArrayList<>();
        for (NexusAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
