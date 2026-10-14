package com.acme.finance.investor.capitalcall.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call draft. */
public record CapitalCallDraftValidator(List<CapitalCallDraftRule> rules) {
    public List<String> validate(CapitalCallDraft item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
