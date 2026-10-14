package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation rule. */
public record AttestationRuleValidator(List<AttestationRuleRule> rules) {
    public List<String> validate(AttestationRule item) {
        List<String> problems = new ArrayList<>();
        for (AttestationRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
