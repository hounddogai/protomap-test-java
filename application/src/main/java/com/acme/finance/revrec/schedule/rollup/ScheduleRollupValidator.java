package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule rollup. */
public record ScheduleRollupValidator(List<ScheduleRollupRule> rules) {
    public List<String> validate(ScheduleRollup item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
