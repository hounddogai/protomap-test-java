package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation cycle. */
public record AttestationCycleValidator(List<AttestationCycleRule> rules) {
    public List<String> validate(AttestationCycle item) {
        List<String> problems = new ArrayList<>();
        for (AttestationCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
