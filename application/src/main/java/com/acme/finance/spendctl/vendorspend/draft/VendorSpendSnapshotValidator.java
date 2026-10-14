package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend snapshot. */
public record VendorSpendSnapshotValidator(List<VendorSpendSnapshotRule> rules) {
    public List<String> validate(VendorSpendSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
