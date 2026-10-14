package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule template. */
public record ScheduleTemplateValidator(List<ScheduleTemplateRule> rules) {
    public List<String> validate(ScheduleTemplate item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
