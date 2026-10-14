package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict attestation baseline. */
public record StrictAttestationBaselineValidator(List<StrictAttestationBaselineRule> rules) {
    public List<String> validate(StrictAttestationBaseline item) {
        List<String> problems = new ArrayList<>();
        for (StrictAttestationBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictAttestationBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictAttestationBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictAttestationBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
