package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination checkpoint. */
public record EliminationCheckpointValidator(List<EliminationCheckpointRule> rules) {
    public List<String> validate(EliminationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (EliminationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
