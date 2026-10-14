package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched attestation metric. */
public record BatchedAttestationMetricValidator(List<BatchedAttestationMetricRule> rules) {
    public List<String> validate(BatchedAttestationMetric item) {
        List<String> problems = new ArrayList<>();
        for (BatchedAttestationMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedAttestationMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedAttestationMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedAttestationMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
