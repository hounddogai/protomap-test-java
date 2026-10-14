package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched nexus ledger. */
public record BatchedNexusLedgerValidator(List<BatchedNexusLedgerRule> rules) {
    public List<String> validate(BatchedNexusLedger item) {
        List<String> problems = new ArrayList<>();
        for (BatchedNexusLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedNexusLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedNexusLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedNexusLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
