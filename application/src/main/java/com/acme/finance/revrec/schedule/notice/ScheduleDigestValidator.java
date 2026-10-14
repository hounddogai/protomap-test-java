package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule digest. */
public record ScheduleDigestValidator(List<ScheduleDigestRule> rules) {
    public List<String> validate(ScheduleDigest item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
