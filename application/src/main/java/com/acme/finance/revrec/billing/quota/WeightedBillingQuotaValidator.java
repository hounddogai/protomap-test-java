package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted billing quota. */
public record WeightedBillingQuotaValidator(List<WeightedBillingQuotaRule> rules) {
    public List<String> validate(WeightedBillingQuota item) {
        List<String> problems = new ArrayList<>();
        for (WeightedBillingQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedBillingQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedBillingQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedBillingQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
