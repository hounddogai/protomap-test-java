package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary billing draft. */
public record PrimaryBillingDraftValidator(List<PrimaryBillingDraftRule> rules) {
    public List<String> validate(PrimaryBillingDraft item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryBillingDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryBillingDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryBillingDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryBillingDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
