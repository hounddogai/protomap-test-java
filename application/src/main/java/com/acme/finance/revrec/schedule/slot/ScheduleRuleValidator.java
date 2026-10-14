package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule rule. */
public record ScheduleRuleValidator(List<ScheduleRuleRule> rules) {
    public List<String> validate(ScheduleRule item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
