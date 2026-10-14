package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending receipt allocation. */
public record PendingReceiptAllocationValidator(List<PendingReceiptAllocationRule> rules) {
    public List<String> validate(PendingReceiptAllocation item) {
        List<String> problems = new ArrayList<>();
        for (PendingReceiptAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingReceiptAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingReceiptAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingReceiptAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
