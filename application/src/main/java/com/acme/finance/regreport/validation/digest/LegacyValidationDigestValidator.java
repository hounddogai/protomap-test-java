package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy validation digest. */
public record LegacyValidationDigestValidator(List<LegacyValidationDigestRule> rules) {
    public List<String> validate(LegacyValidationDigest item) {
        List<String> problems = new ArrayList<>();
        for (LegacyValidationDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyValidationDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyValidationDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyValidationDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
