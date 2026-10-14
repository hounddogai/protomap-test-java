package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral checkpoint. */
public record DeferralCheckpointValidator(List<DeferralCheckpointRule> rules) {
    public List<String> validate(DeferralCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (DeferralCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
