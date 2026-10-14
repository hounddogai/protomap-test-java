package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual billing policy. */
public record ManualBillingPolicyValidator(List<ManualBillingPolicyRule> rules) {
    public List<String> validate(ManualBillingPolicy item) {
        List<String> problems = new ArrayList<>();
        for (ManualBillingPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualBillingPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualBillingPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualBillingPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
