package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease ledger. */
public record LeaseLedgerValidator(List<LeaseLedgerRule> rules) {
    public List<String> validate(LeaseLedger item) {
        List<String> problems = new ArrayList<>();
        for (LeaseLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
