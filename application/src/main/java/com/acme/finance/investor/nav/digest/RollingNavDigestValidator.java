package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling nav digest. */
public record RollingNavDigestValidator(List<RollingNavDigestRule> rules) {
    public List<String> validate(RollingNavDigest item) {
        List<String> problems = new ArrayList<>();
        for (RollingNavDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingNavDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingNavDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingNavDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
