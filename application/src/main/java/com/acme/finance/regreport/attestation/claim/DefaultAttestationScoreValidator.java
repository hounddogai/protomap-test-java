package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default attestation score. */
public record DefaultAttestationScoreValidator(List<DefaultAttestationScoreRule> rules) {
    public List<String> validate(DefaultAttestationScore item) {
        List<String> problems = new ArrayList<>();
        for (DefaultAttestationScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultAttestationScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultAttestationScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultAttestationScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
