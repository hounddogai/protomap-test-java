package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary spend limit digest. */
public record PrimarySpendLimitDigestValidator(List<PrimarySpendLimitDigestRule> rules) {
    public List<String> validate(PrimarySpendLimitDigest item) {
        List<String> problems = new ArrayList<>();
        for (PrimarySpendLimitDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimarySpendLimitDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimarySpendLimitDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimarySpendLimitDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
