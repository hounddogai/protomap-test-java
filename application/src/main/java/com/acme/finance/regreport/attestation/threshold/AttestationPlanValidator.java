package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation plan. */
public record AttestationPlanValidator(List<AttestationPlanRule> rules) {
    public List<String> validate(AttestationPlan item) {
        List<String> problems = new ArrayList<>();
        for (AttestationPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
