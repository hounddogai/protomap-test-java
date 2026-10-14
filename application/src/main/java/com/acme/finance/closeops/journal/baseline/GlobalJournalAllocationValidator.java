package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global journal allocation. */
public record GlobalJournalAllocationValidator(List<GlobalJournalAllocationRule> rules) {
    public List<String> validate(GlobalJournalAllocation item) {
        List<String> problems = new ArrayList<>();
        for (GlobalJournalAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalJournalAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalJournalAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalJournalAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
