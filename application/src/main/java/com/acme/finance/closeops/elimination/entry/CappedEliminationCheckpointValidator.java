package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped elimination checkpoint. */
public record CappedEliminationCheckpointValidator(List<CappedEliminationCheckpointRule> rules) {
    public List<String> validate(CappedEliminationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (CappedEliminationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedEliminationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedEliminationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedEliminationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
