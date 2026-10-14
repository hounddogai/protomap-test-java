package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend bundle. */
public record VendorSpendBundleValidator(List<VendorSpendBundleRule> rules) {
    public List<String> validate(VendorSpendBundle item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
