package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a receipt entry. */
public record ReceiptEntryValidator(List<ReceiptEntryRule> rules) {
    public List<String> validate(ReceiptEntry item) {
        List<String> problems = new ArrayList<>();
        for (ReceiptEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReceiptEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReceiptEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReceiptEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
