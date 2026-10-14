package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation target. */
public record AttestationTargetValidator(List<AttestationTargetRule> rules) {
    public List<String> validate(AttestationTarget item) {
        List<String> problems = new ArrayList<>();
        for (AttestationTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
