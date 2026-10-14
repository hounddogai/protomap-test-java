package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient renewal variance. */
public record LenientRenewalVarianceValidator(List<LenientRenewalVarianceRule> rules) {
    public List<String> validate(LenientRenewalVariance item) {
        List<String> problems = new ArrayList<>();
        for (LenientRenewalVarianceRule rule : rules) {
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

    public void requireValid(LenientRenewalVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientRenewalVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientRenewalVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
