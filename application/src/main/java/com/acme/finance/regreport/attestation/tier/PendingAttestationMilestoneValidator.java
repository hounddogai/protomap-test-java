package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending attestation milestone. */
public record PendingAttestationMilestoneValidator(List<PendingAttestationMilestoneRule> rules) {
    public List<String> validate(PendingAttestationMilestone item) {
        List<String> problems = new ArrayList<>();
        for (PendingAttestationMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingAttestationMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingAttestationMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingAttestationMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
