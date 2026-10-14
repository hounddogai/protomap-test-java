package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation adjustment. */
public record AttestationAdjustmentValidator(List<AttestationAdjustmentRule> rules) {
    public List<String> validate(AttestationAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (AttestationAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
