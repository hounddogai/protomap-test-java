package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral digest. */
public record DeferralDigestValidator(List<DeferralDigestRule> rules) {
    public List<String> validate(DeferralDigest item) {
        List<String> problems = new ArrayList<>();
        for (DeferralDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
