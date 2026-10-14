package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending capital call draft. */
public record PendingCapitalCallDraftValidator(List<PendingCapitalCallDraftRule> rules) {
    public List<String> validate(PendingCapitalCallDraft item) {
        List<String> problems = new ArrayList<>();
        for (PendingCapitalCallDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingCapitalCallDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingCapitalCallDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingCapitalCallDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
