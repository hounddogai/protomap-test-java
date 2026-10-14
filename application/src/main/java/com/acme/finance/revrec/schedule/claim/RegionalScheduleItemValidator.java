package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional schedule item. */
public record RegionalScheduleItemValidator(List<RegionalScheduleItemRule> rules) {
    public List<String> validate(RegionalScheduleItem item) {
        List<String> problems = new ArrayList<>();
        for (RegionalScheduleItemRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalScheduleItem item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalScheduleItem> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalScheduleItem item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
