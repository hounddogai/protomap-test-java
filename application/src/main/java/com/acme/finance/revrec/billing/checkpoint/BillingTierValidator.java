package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a billing tier. */
public record BillingTierValidator(List<BillingTierRule> rules) {
    public List<String> validate(BillingTier item) {
        List<String> problems = new ArrayList<>();
        for (BillingTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BillingTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BillingTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BillingTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
