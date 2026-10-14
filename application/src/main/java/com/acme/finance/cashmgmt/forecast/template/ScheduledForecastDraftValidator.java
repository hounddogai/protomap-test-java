package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled forecast draft. */
public record ScheduledForecastDraftValidator(List<ScheduledForecastDraftRule> rules) {
    public List<String> validate(ScheduledForecastDraft item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledForecastDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledForecastDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledForecastDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledForecastDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
