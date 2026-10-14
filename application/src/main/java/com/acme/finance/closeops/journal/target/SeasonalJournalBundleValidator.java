package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal journal bundle. */
public record SeasonalJournalBundleValidator(List<SeasonalJournalBundleRule> rules) {
    public List<String> validate(SeasonalJournalBundle item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalJournalBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalJournalBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalJournalBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalJournalBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
