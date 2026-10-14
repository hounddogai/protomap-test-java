package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a reconciliation checkpoint. */
public record ReconciliationCheckpointValidator(List<ReconciliationCheckpointRule> rules) {
    public List<String> validate(ReconciliationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (ReconciliationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReconciliationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReconciliationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReconciliationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
