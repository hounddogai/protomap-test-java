package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default reconciliation agreement. */
public record DefaultReconciliationAgreementValidator(List<DefaultReconciliationAgreementRule> rules) {
    public List<String> validate(DefaultReconciliationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (DefaultReconciliationAgreementRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(DefaultReconciliationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultReconciliationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultReconciliationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
