package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a attestation manifest. */
public record AttestationManifestValidator(List<AttestationManifestRule> rules) {
    public List<String> validate(AttestationManifest item) {
        List<String> problems = new ArrayList<>();
        for (AttestationManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AttestationManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AttestationManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AttestationManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
