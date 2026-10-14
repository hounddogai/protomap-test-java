package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a receipt exception. */
public record ReceiptExceptionValidator(List<ReceiptExceptionRule> rules) {
    public List<String> validate(ReceiptException item) {
        List<String> problems = new ArrayList<>();
        for (ReceiptExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReceiptException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReceiptException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReceiptException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
