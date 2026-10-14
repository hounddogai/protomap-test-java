package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending credit line agreement. */
public record PendingCreditLineAgreementValidator(List<PendingCreditLineAgreementRule> rules) {
    public List<String> validate(PendingCreditLineAgreement item) {
        List<String> problems = new ArrayList<>();
        for (PendingCreditLineAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingCreditLineAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingCreditLineAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingCreditLineAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
