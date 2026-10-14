package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global journal group. */
public record GlobalJournalGroupValidator(List<GlobalJournalGroupRule> rules) {
    public List<String> validate(GlobalJournalGroup item) {
        List<String> problems = new ArrayList<>();
        for (GlobalJournalGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalJournalGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalJournalGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalJournalGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
