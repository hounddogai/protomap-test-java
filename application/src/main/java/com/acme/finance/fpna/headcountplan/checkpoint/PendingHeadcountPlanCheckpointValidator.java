package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending headcount plan checkpoint. */
public record PendingHeadcountPlanCheckpointValidator(List<PendingHeadcountPlanCheckpointRule> rules) {
    public List<String> validate(PendingHeadcountPlanCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (PendingHeadcountPlanCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingHeadcountPlanCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingHeadcountPlanCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingHeadcountPlanCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
