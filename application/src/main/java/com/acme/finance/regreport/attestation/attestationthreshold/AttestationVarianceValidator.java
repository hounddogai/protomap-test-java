package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation variance. */
public record AttestationVarianceValidator(List<AttestationVarianceRule> rules) {
    public List<String> validate(AttestationVariance item) {
        List<String> problems = new ArrayList<>();
        for (AttestationVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
