package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive attestation slot. */
public record AdaptiveAttestationSlotValidator(List<AdaptiveAttestationSlotRule> rules) {
    public List<String> validate(AdaptiveAttestationSlot item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveAttestationSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveAttestationSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveAttestationSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveAttestationSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
