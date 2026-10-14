package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling elimination digest. */
public record RollingEliminationDigestValidator(List<RollingEliminationDigestRule> rules) {
    public List<String> validate(RollingEliminationDigest item) {
        List<String> problems = new ArrayList<>();
        for (RollingEliminationDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingEliminationDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingEliminationDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingEliminationDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
