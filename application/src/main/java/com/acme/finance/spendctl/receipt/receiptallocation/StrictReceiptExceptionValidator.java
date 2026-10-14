package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict receipt exception. */
public record StrictReceiptExceptionValidator(List<StrictReceiptExceptionRule> rules) {
    public List<String> validate(StrictReceiptException item) {
        List<String> problems = new ArrayList<>();
        for (StrictReceiptExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictReceiptException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictReceiptException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictReceiptException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
