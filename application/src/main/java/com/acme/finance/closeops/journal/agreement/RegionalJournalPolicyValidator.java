package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional journal policy. */
public record RegionalJournalPolicyValidator(List<RegionalJournalPolicyRule> rules) {
    public List<String> validate(RegionalJournalPolicy item) {
        List<String> problems = new ArrayList<>();
        for (RegionalJournalPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalJournalPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalJournalPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalJournalPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
