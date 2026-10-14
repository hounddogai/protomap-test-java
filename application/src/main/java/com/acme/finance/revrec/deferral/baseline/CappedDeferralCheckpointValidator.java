package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped deferral checkpoint. */
public record CappedDeferralCheckpointValidator(List<CappedDeferralCheckpointRule> rules) {
    public List<String> validate(CappedDeferralCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (CappedDeferralCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedDeferralCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedDeferralCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedDeferralCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
