package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a billing manifest. */
public record BillingManifestValidator(List<BillingManifestRule> rules) {
    public List<String> validate(BillingManifest item) {
        List<String> problems = new ArrayList<>();
        for (BillingManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BillingManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BillingManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BillingManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
