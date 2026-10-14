package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional journal forecast. */
public record RegionalJournalForecastValidator(List<RegionalJournalForecastRule> rules) {
    public List<String> validate(RegionalJournalForecast item) {
        List<String> problems = new ArrayList<>();
        for (RegionalJournalForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalJournalForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalJournalForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalJournalForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
