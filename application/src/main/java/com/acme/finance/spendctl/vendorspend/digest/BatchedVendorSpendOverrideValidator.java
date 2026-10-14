package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched vendor spend override. */
public record BatchedVendorSpendOverrideValidator(List<BatchedVendorSpendOverrideRule> rules) {
    public List<String> validate(BatchedVendorSpendOverride item) {
        List<String> problems = new ArrayList<>();
        for (BatchedVendorSpendOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedVendorSpendOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedVendorSpendOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedVendorSpendOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
