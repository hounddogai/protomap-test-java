package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation batch. */
public record AttestationBatchValidator(List<AttestationBatchRule> rules) {
    public List<String> validate(AttestationBatch item) {
        List<String> problems = new ArrayList<>();
        for (AttestationBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
