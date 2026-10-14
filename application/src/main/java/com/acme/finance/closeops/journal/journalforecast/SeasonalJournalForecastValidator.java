package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal journal forecast. */
public record SeasonalJournalForecastValidator(List<SeasonalJournalForecastRule> rules) {
    public List<String> validate(SeasonalJournalForecast item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalJournalForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalJournalForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalJournalForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalJournalForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
