package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy schedule target. */
public record LegacyScheduleTargetValidator(List<LegacyScheduleTargetRule> rules) {
    public List<String> validate(LegacyScheduleTarget item) {
        List<String> problems = new ArrayList<>();
        for (LegacyScheduleTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyScheduleTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyScheduleTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyScheduleTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
