package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease agreement. */
public record LeaseAgreementValidator(List<LeaseAgreementRule> rules) {
    public List<String> validate(LeaseAgreement item) {
        List<String> problems = new ArrayList<>();
        for (LeaseAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
