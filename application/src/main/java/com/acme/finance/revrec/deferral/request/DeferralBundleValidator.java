package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral bundle. */
public record DeferralBundleValidator(List<DeferralBundleRule> rules) {
    public List<String> validate(DeferralBundle item) {
        List<String> problems = new ArrayList<>();
        for (DeferralBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
