package com.acme.finance.revrec.billing.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a billing rollup. */
public record BillingRollupValidator(List<BillingRollupRule> rules) {
    public List<String> validate(BillingRollup item) {
        List<String> problems = new ArrayList<>();
        for (BillingRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BillingRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BillingRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BillingRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
