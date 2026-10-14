package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a billing bundle. */
public record BillingBundleValidator(List<BillingBundleRule> rules) {
    public List<String> validate(BillingBundle item) {
        List<String> problems = new ArrayList<>();
        for (BillingBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BillingBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BillingBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BillingBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
