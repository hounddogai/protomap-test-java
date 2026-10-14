package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation checkpoint. */
public record AttestationCheckpointValidator(List<AttestationCheckpointRule> rules) {
    public List<String> validate(AttestationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (AttestationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
