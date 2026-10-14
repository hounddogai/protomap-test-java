package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend adjustment. */
public record VendorSpendAdjustmentValidator(List<VendorSpendAdjustmentRule> rules) {
    public List<String> validate(VendorSpendAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
