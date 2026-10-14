package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict nav digest. */
public record StrictNavDigestValidator(List<StrictNavDigestRule> rules) {
    public List<String> validate(StrictNavDigest item) {
        List<String> problems = new ArrayList<>();
        for (StrictNavDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictNavDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictNavDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictNavDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
