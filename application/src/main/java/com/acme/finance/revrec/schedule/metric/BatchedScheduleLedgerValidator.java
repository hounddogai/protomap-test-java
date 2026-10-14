package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched schedule ledger. */
public record BatchedScheduleLedgerValidator(List<BatchedScheduleLedgerRule> rules) {
    public List<String> validate(BatchedScheduleLedger item) {
        List<String> problems = new ArrayList<>();
        for (BatchedScheduleLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedScheduleLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedScheduleLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedScheduleLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
