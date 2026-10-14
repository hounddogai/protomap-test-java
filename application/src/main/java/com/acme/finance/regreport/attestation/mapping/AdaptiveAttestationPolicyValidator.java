package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive attestation policy. */
public record AdaptiveAttestationPolicyValidator(List<AdaptiveAttestationPolicyRule> rules) {
    public List<String> validate(AdaptiveAttestationPolicy item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveAttestationPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveAttestationPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveAttestationPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveAttestationPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
