package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus schedule. */
public record NexusScheduleValidator(List<NexusScheduleRule> rules) {
    public List<String> validate(NexusSchedule item) {
        List<String> problems = new ArrayList<>();
        for (NexusScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusSchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusSchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusSchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
