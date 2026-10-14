package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment ledger. */
public record CommitmentLedgerValidator(List<CommitmentLedgerRule> rules) {
    public List<String> validate(CommitmentLedger item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
