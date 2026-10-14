package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a receipt digest. */
public record ReceiptDigestValidator(List<ReceiptDigestRule> rules) {
    public List<String> validate(ReceiptDigest item) {
        List<String> problems = new ArrayList<>();
        for (ReceiptDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReceiptDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReceiptDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReceiptDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
