package com.acme.finance.spendctl.receipt.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a receipt claim. */
public record ReceiptClaimValidator(List<ReceiptClaimRule> rules) {
    public List<String> validate(ReceiptClaim item) {
        List<String> problems = new ArrayList<>();
        for (ReceiptClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReceiptClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReceiptClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReceiptClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
