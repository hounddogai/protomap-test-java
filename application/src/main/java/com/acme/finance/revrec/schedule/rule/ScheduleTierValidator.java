package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule tier. */
public record ScheduleTierValidator(List<ScheduleTierRule> rules) {
    public List<String> validate(ScheduleTier item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
