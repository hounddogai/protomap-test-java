package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation quota. */
public record AttestationQuotaValidator(List<AttestationQuotaRule> rules) {
    public List<String> validate(AttestationQuota item) {
        List<String> problems = new ArrayList<>();
        for (AttestationQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
