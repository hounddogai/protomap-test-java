package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus record. */
public record NexusRecordValidator(List<NexusRecordRule> rules) {
    public List<String> validate(NexusRecord item) {
        List<String> problems = new ArrayList<>();
        for (NexusRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
