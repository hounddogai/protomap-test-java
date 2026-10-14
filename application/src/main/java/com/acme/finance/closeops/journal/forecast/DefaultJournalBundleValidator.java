package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default journal bundle. */
public record DefaultJournalBundleValidator(List<DefaultJournalBundleRule> rules) {
    public List<String> validate(DefaultJournalBundle item) {
        List<String> problems = new ArrayList<>();
        for (DefaultJournalBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultJournalBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultJournalBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultJournalBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
