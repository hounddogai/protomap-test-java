package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a billing agreement. */
public record BillingAgreementValidator(List<BillingAgreementRule> rules) {
    public List<String> validate(BillingAgreement item) {
        List<String> problems = new ArrayList<>();
        for (BillingAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BillingAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BillingAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BillingAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
