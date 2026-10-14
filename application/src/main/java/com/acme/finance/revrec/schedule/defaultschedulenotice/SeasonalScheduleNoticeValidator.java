package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal schedule notice. */
public record SeasonalScheduleNoticeValidator(List<SeasonalScheduleNoticeRule> rules) {
    public List<String> validate(SeasonalScheduleNotice item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalScheduleNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalScheduleNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalScheduleNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalScheduleNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
