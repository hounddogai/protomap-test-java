package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling journal forecast. */
public record RollingJournalForecastValidator(List<RollingJournalForecastRule> rules) {
    public List<String> validate(RollingJournalForecast item) {
        List<String> problems = new ArrayList<>();
        for (RollingJournalForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingJournalForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingJournalForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingJournalForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
