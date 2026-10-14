package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a vendor spend window. */
public record VendorSpendWindowValidator(List<VendorSpendWindowRule> rules) {
    public List<String> validate(VendorSpendWindow item) {
        List<String> problems = new ArrayList<>();
        for (VendorSpendWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VendorSpendWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VendorSpendWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VendorSpendWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
