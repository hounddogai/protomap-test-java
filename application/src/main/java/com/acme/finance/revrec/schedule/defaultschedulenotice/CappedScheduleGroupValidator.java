package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped schedule group. */
public record CappedScheduleGroupValidator(List<CappedScheduleGroupRule> rules) {
    public List<String> validate(CappedScheduleGroup item) {
        List<String> problems = new ArrayList<>();
        for (CappedScheduleGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedScheduleGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedScheduleGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedScheduleGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
