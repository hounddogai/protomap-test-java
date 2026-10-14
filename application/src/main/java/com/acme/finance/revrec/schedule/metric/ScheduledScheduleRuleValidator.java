package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled schedule rule. */
public record ScheduledScheduleRuleValidator(List<ScheduledScheduleRuleRule> rules) {
    public List<String> validate(ScheduledScheduleRule item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledScheduleRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledScheduleRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledScheduleRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledScheduleRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
