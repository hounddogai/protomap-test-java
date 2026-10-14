package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling pool digest. */
public record RollingPoolDigestValidator(List<RollingPoolDigestRule> rules) {
    public List<String> validate(RollingPoolDigest item) {
        List<String> problems = new ArrayList<>();
        for (RollingPoolDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingPoolDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingPoolDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingPoolDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
