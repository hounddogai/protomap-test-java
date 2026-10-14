package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling credit line bundle. */
public record RollingCreditLineBundleValidator(List<RollingCreditLineBundleRule> rules) {
    public List<String> validate(RollingCreditLineBundle item) {
        List<String> problems = new ArrayList<>();
        for (RollingCreditLineBundleRule rule : rules) {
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

    public void requireValid(RollingCreditLineBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingCreditLineBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingCreditLineBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
