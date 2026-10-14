package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling vendor spend baseline. */
public record RollingVendorSpendBaselineValidator(List<RollingVendorSpendBaselineRule> rules) {
    public List<String> validate(RollingVendorSpendBaseline item) {
        List<String> problems = new ArrayList<>();
        for (RollingVendorSpendBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingVendorSpendBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingVendorSpendBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingVendorSpendBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
