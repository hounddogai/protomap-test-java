package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled attestation baseline. */
public record ScheduledAttestationBaselineValidator(List<ScheduledAttestationBaselineRule> rules) {
    public List<String> validate(ScheduledAttestationBaseline item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledAttestationBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledAttestationBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledAttestationBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledAttestationBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
