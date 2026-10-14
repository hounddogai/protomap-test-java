package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback spend limit digest. */
public record FallbackSpendLimitDigestValidator(List<FallbackSpendLimitDigestRule> rules) {
    public List<String> validate(FallbackSpendLimitDigest item) {
        List<String> problems = new ArrayList<>();
        for (FallbackSpendLimitDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackSpendLimitDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackSpendLimitDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackSpendLimitDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
