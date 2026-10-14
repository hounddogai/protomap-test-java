package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus ledger. */
public record NexusLedgerValidator(List<NexusLedgerRule> rules) {
    public List<String> validate(NexusLedger item) {
        List<String> problems = new ArrayList<>();
        for (NexusLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
