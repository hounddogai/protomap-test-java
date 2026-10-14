package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient accrual digest. */
public record LenientAccrualDigestValidator(List<LenientAccrualDigestRule> rules) {
    public List<String> validate(LenientAccrualDigest item) {
        List<String> problems = new ArrayList<>();
        for (LenientAccrualDigestRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(LenientAccrualDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientAccrualDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientAccrualDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
