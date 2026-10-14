package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a receipt record. */
public record ReceiptRecordValidator(List<ReceiptRecordRule> rules) {
    public List<String> validate(ReceiptRecord item) {
        List<String> problems = new ArrayList<>();
        for (ReceiptRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReceiptRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReceiptRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReceiptRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
