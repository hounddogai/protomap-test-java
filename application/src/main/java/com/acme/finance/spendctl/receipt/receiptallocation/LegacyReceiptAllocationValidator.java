package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy receipt allocation. */
public record LegacyReceiptAllocationValidator(List<LegacyReceiptAllocationRule> rules) {
    public List<String> validate(LegacyReceiptAllocation item) {
        List<String> problems = new ArrayList<>();
        for (LegacyReceiptAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyReceiptAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyReceiptAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyReceiptAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
