package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary deferral tier. */
public record PrimaryDeferralTierValidator(List<PrimaryDeferralTierRule> rules) {
    public List<String> validate(PrimaryDeferralTier item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryDeferralTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryDeferralTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryDeferralTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryDeferralTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
