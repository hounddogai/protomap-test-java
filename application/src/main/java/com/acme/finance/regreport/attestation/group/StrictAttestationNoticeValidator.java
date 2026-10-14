package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict attestation notice. */
public record StrictAttestationNoticeValidator(List<StrictAttestationNoticeRule> rules) {
    public List<String> validate(StrictAttestationNotice item) {
        List<String> problems = new ArrayList<>();
        for (StrictAttestationNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictAttestationNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictAttestationNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictAttestationNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
