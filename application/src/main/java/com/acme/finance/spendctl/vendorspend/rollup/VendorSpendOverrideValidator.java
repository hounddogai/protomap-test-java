package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend override. */
public record VendorSpendOverrideValidator(List<VendorSpendOverrideRule> rules) {
    public List<String> validate(VendorSpendOverride item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
