package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive elimination checkpoint. */
public record AdaptiveEliminationCheckpointValidator(List<AdaptiveEliminationCheckpointRule> rules) {
    public List<String> validate(AdaptiveEliminationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveEliminationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveEliminationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveEliminationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveEliminationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
