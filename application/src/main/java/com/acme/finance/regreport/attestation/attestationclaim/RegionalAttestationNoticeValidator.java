package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional attestation notice. */
public record RegionalAttestationNoticeValidator(List<RegionalAttestationNoticeRule> rules) {
    public List<String> validate(RegionalAttestationNotice item) {
        List<String> problems = new ArrayList<>();
        for (RegionalAttestationNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalAttestationNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalAttestationNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalAttestationNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
