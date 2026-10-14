package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capital call ledger. */
public record CapitalCallLedgerValidator(List<CapitalCallLedgerRule> rules) {
    public List<String> validate(CapitalCallLedger item) {
        List<String> problems = new ArrayList<>();
        for (CapitalCallLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CapitalCallLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CapitalCallLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CapitalCallLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
