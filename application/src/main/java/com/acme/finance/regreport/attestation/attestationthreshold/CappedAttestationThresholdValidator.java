package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped attestation threshold. */
public record CappedAttestationThresholdValidator(List<CappedAttestationThresholdRule> rules) {
    public List<String> validate(CappedAttestationThreshold item) {
        List<String> problems = new ArrayList<>();
        for (CappedAttestationThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedAttestationThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedAttestationThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedAttestationThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
