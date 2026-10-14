package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual receipt agreement. */
public record ManualReceiptAgreementValidator(List<ManualReceiptAgreementRule> rules) {
    public List<String> validate(ManualReceiptAgreement item) {
        List<String> problems = new ArrayList<>();
        for (ManualReceiptAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualReceiptAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualReceiptAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualReceiptAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
