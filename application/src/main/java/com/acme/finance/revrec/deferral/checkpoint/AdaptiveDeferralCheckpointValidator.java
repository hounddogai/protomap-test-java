package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive deferral checkpoint. */
public record AdaptiveDeferralCheckpointValidator(List<AdaptiveDeferralCheckpointRule> rules) {
    public List<String> validate(AdaptiveDeferralCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveDeferralCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveDeferralCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveDeferralCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveDeferralCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
