package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive journal mapping. */
public record AdaptiveJournalMappingValidator(List<AdaptiveJournalMappingRule> rules) {
    public List<String> validate(AdaptiveJournalMapping item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveJournalMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveJournalMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveJournalMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveJournalMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
