package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation override. */
public record AttestationOverrideValidator(List<AttestationOverrideRule> rules) {
    public List<String> validate(AttestationOverride item) {
        List<String> problems = new ArrayList<>();
        for (AttestationOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
